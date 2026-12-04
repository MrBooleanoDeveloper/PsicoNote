package com.psiconote.pro;
import android.media.*;
import org.vosk.Model;
import org.vosk.Recognizer;
import org.json.JSONObject;

final class VoiceEngine {
    interface Listener {void partial(String s);void text(String s);void level(int v);void ended(String error);}
    private final Model model;private final Listener listener;private volatile boolean running=true;
    VoiceEngine(Model m,Listener l){model=m;listener=l;}
    void start(){new Thread(this::run,"PsicoNote-voice").start();}
    void stop(){running=false;}
    private String field(String json,String name){try{return new JSONObject(json).optString(name,"");}catch(Exception e){return "";}}
    private void run(){AudioRecord audio=null;Recognizer rec=null;String error=null;try{
        int rate=16000, min=AudioRecord.getMinBufferSize(rate,AudioFormat.CHANNEL_IN_MONO,AudioFormat.ENCODING_PCM_16BIT);
        if(min<=0)throw new IllegalStateException();
        audio=new AudioRecord(MediaRecorder.AudioSource.VOICE_RECOGNITION,rate,AudioFormat.CHANNEL_IN_MONO,AudioFormat.ENCODING_PCM_16BIT,Math.max(min,6400));
        if(audio.getState()!=AudioRecord.STATE_INITIALIZED)throw new IllegalStateException();
        rec=new Recognizer(model,rate);short[] buffer=new short[1600];audio.startRecording();if(audio.getRecordingState()!=AudioRecord.RECORDSTATE_RECORDING)throw new IllegalStateException();
        while(running){int n=audio.read(buffer,0,buffer.length);if(n<0)throw new IllegalStateException();if(n==0)continue;double sum=0;for(int i=0;i<n;i++)sum+=(double)buffer[i]*buffer[i];listener.level((int)Math.min(100,Math.sqrt(sum/n)/32768*400));
            if(rec.acceptWaveForm(buffer,n)){String t=field(rec.getResult(),"text");if(!t.isEmpty())listener.text(t);listener.partial("");}else listener.partial(field(rec.getPartialResult(),"partial"));
        }
    }catch(Exception|LinkageError e){error="No se pudo continuar con el micrófono. Revisá permisos y disponibilidad.";}finally{
        if(audio!=null){try{audio.stop();}catch(Exception ignored){}audio.release();}
        if(rec!=null){try{String t=field(rec.getFinalResult(),"text");if(!t.isEmpty())listener.text(t);}catch(Exception ignored){}rec.close();}
        listener.level(0);listener.ended(error);
    }}
}
