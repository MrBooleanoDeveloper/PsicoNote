# PsicoNote Pro Mobile 1.0
Proyecto nativo Android, Java. Independiente de la edición de escritorio y de la otra edición móvil. No requiere PC durante el uso.

## Compilar el APK
1. Descomprimir el ZIP y abrir esta carpeta (la que contiene settings.gradle) en Android Studio.
2. En SDK Manager instalar Android SDK Platform 35 y Build Tools 35.0.0. Seleccionar JDK 17 o el JDK incorporado compatible con AGP.
3. Sincronizar Gradle. Este proyecto utiliza Android Gradle Plugin 8.9.1 / Gradle 8.11.1. Si el IDE pide Gradle, seleccionar una instalación de Gradle 8.11.1 o descargarla desde https://gradle.org/releases/. No se incluye el binario del wrapper.
4. Build > Build Bundle(s) / APK(s) > Build APK(s). El APK de depuración se guarda en app/build/outputs/apk/debug/app-debug.apk. También se puede ejecutar `gradle assembleDebug` con Gradle instalado.
5. Copiar el APK al teléfono e instalarlo (autorizar la instalación desde el origen correspondiente). Android 8.0 o posterior.

## Modelo de español (una sola vez)
- Descargar el ZIP oficial: https://alphacephei.com/vosk/models/vosk-model-small-es-0.42.zip (39 MB aproximadamente). No descomprimirlo.
- Abrir PsicoNote y pulsar Importar modelo ZIP. Seleccionar el archivo de Descargas. Se extrae en el almacenamiento privado de la aplicación.
- Cuando indique Español · modelo instalado, marcar el consentimiento e iniciar. La aplicación no declara permiso de Internet; no usa servicios de transcripción externos.

## Uso
Iniciar > hablar > pausar/reanudar o finalizar. Las hipótesis parciales aparecen arriba del editor; los segmentos confirmados se agregan al texto editable. Al finalizar se procesa el último fragmento. Revisar la transcripción: Vosk puede omitir o confundir palabras, puntuación y voces superpuestas. No distingue interlocutores automáticamente.
Exportar a TXT, DOCX o PDF mediante el selector de archivos de Android; elegir almacenamiento local y evitar servicios de nube para datos clínicos. Copiar usa el portapapeles del sistema. No guarda el audio. La grabación se pausa al cambiar de aplicación o apagar la pantalla (mantiene la pantalla encendida durante la sesión). No funciona como grabadora en segundo plano.
Pro: Guardar manualmente con código del paciente. Historial permite buscar, abrir y eliminar. Las etiquetas de interlocutores se añaden manualmente. El historial se guarda sin cifrado en archivos JSON privados de la app.

## Privacidad y límites
Sin cuentas, anuncios, conexión obligatoria ni cifrado de aplicación. Copias de seguridad automáticas desactivadas. La desinstalación borra el modelo y los datos privados. El dispositivo y los archivos exportados deben estar protegidos. Consentimiento del paciente, revisión de cada transcripción y pruebas con datos ficticios antes de cualquier uso clínico. La app no reemplaza el juicio profesional.

## Estado de validación
Proyecto fuente, no APK compilado. No se dispone de Android SDK/Gradle ni teléfono de prueba en el entorno de generación. No se ha validado compatibilidad, precisión, batería, estabilidad de sesiones largas o requisitos clínicos. Se comprobó la estructura del proyecto y el análisis sintáctico de Java, no la resolución de dependencias o compilación Android.
Dependencias: Vosk Android 0.3.75 y JNA 5.18.1. Referencia: https://github.com/alphacep/vosk-android-demo. Modelo español de Alpha Cephei bajo Apache 2.0: https://alphacephei.com/vosk/models.
