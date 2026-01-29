# Importamos la función para leer archivos .wav
from scipy.io import wavfile

# Importamos NumPy para cálculos numéricos
import numpy as np

# Importamos el módulo de reconocimiento de voz
import speech_recognition as sr

# Función para grabar la voz del usuario y transcribirla
def grabar_voz(nombre_archivo):
    r = sr.Recognizer()  # Creamos un reconocedor de voz
    with sr.Microphone() as source:
        print("🎙 Repite la frase para autenticarte:")
        audio = r.listen(source)  # Escuchamos la voz del usuario

        # Guardamos el audio en un archivo WAV
        with open(nombre_archivo, "wb") as f:
            f.write(audio.get_wav_data())

        print("✅ Voz de prueba guardada.\n")

    # Intentamos transcribir el audio a texto usando Google
    try:
        frase = r.recognize_google(audio, language="es-ES")
        print("📝 Frase detectada:", frase)
        return frase
    except sr.UnknownValueError:
        print("❌ No se pudo reconocer la frase.")
        return ""
    except sr.RequestError:
        print("❌ Error al conectar con el servicio de reconocimiento.")
        return ""

# Función para comparar dos archivos de audio y calcular la similitud
def calcular_similitud(archivo1, archivo2):
    sr1, data1 = wavfile.read(archivo1)  # Leemos el primer archivo de audio
    sr2, data2 = wavfile.read(archivo2)  # Leemos el segundo archivo de audio

    # Aseguramos que ambas señales tengan la misma duración
    min_len = min(len(data1), len(data2))
    data1 = data1[:min_len]
    data2 = data2[:min_len]

    # Calculamos el error cuadrático medio (MSE)
    mse = np.mean((data1 - data2) ** 2)

    # Convertimos el MSE a un porcentaje de similitud
    max_mse = 10000  # Umbral arbitrario para similitud máxima
    similitud = max(0, 100 - (mse / max_mse) * 100)

    return round(similitud, 2)

# ======= PROCESO DE AUTENTICACIÓN =======

# Paso 1: Grabar la voz del usuario para autenticación
frase_prueba = grabar_voz("voz_prueba.wav")

# Paso 2: Leer la frase original registrada previamente
with open("frase_registrada.txt", "r") as f:
    frase_original = f.read().strip()

# Paso 3: Calcular la similitud entre la voz registrada y la voz de prueba
similitud = calcular_similitud("voz_registrada.wav", "voz_prueba.wav")
print(f"🎯 Similitud de audio: {similitud}%")

# Paso 4: Verificar si la voz y la frase coinciden
if similitud >= 90 and frase_prueba.lower() == frase_original.lower():
    print("✅ Acceso concedido.")
else:
    print("❌ Acceso denegado.")
