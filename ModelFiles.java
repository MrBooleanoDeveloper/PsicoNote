package com.psiconote.pro;
import android.content.ContentResolver;import android.net.Uri;import java.io.*;import java.util.zip.*;
final class ModelFiles {
 static boolean valid(File f){return new File(f,"am/final.mdl").isFile()&&new File(f,"conf/model.conf").isFile()&&new File(f,"graph").isDirectory();}
 static void erase(File f){if(f.isDirectory()){File[] children=f.listFiles();if(children!=null)for(File c:children)erase(c);}f.delete();}
 static File install(ContentResolver resolver,Uri uri,File base)throws IOException{
  File stage=new File(base,"model-stage");erase(stage);if(!stage.mkdirs())throw new IOException();File target=new File(base,"voice-model"),backup=new File(base,"model-backup");
  long bytes=0;int entries=0;try{
   try(InputStream raw=resolver.openInputStream(uri)){if(raw==null)throw new IOException();try(ZipInputStream zip=new ZipInputStream(new BufferedInputStream(raw))){ZipEntry e;byte[] buf=new byte[32768];String prefix=stage.getCanonicalPath()+File.separator;while((e=zip.getNextEntry())!=null){if(++entries>10000)throw new IOException();File out=new File(stage,e.getName());if(!out.getCanonicalPath().startsWith(prefix))throw new IOException("Ruta inválida");if(e.isDirectory()){if(!out.isDirectory()&&!out.mkdirs())throw new IOException();}else{File p=out.getParentFile();if(!p.isDirectory()&&!p.mkdirs())throw new IOException();try(OutputStream dest=new FileOutputStream(out)){int n;while((n=zip.read(buf))!=-1){bytes+=n;if(bytes>500_000_000L)throw new IOException("Modelo demasiado grande");dest.write(buf,0,n);}}}zip.closeEntry();}}}
   File source=stage;if(!valid(source)){File[] list=stage.listFiles();source=null;if(list!=null)for(File f:list)if(valid(f)){source=f;break;}}if(source==null||!valid(source))throw new IOException("Modelo inválido");
   erase(backup);if(target.exists()&&!target.renameTo(backup))throw new IOException();if(!source.renameTo(target)){backup.renameTo(target);throw new IOException();}erase(backup);return target;
  }finally{erase(stage);}
 }
}
