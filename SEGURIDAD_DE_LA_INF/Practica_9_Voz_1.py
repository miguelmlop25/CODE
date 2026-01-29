# Importamos la biblioteca de reconocimiento de voz de SpeechRecognition
import speech_recognition as sr

# Función para grabar audio desde el micrófono y guardar tanto el archivo de audio como el texto reconocido
def grabar_y_guardar(nombre_archivo, texto_archivo):
    # Creamos un reconocedor de voz
    r = sr.Recognizer()
    
    # Usamos el micrófono como fuente de entrada de audio
    with sr.Microphone() as source:
        print(f"🎙 Di tu frase de autenticación para guardar en '{nombre_archivo}':")
        
        # Escuchamos el audio del micrófono (bloquea hasta que detecta silencio)
        audio = r.listen(source)

        # Guardamos el audio en formato WAV en el archivo especificado
        with open(nombre_archivo, "wb") as f:
            f.write(audio.get_wav_data())
        
        # Intentamos reconocer el texto del audio usando el servicio de Google
        try:
            # Reconocimiento de voz en español (España)
            frase = r.recognize_google(audio, language="es-ES")
            
            # Guardamos el texto reconocido en un archivo de texto
            with open(texto_archivo, "w") as tf:
                tf.write(frase)
            
            print("📝 Frase registrada:", frase)
        
        # Manejo de errores si no se entiende lo que se dijo
        except sr.UnknownValueError:
            print("❌ No se pudo reconocer el audio.")
        
        # Manejo de errores si hay problemas con el servicio de reconocimiento (por ejemplo, sin conexión)
        except sr.RequestError:
            print("❌ Error con el servicio de reconocimiento.")

# Llamamos a la función para grabar y guardar usando nombres de archivo específicos
grabar_y_guardar("voz_registrada.wav", "frase_registrada.txt")
