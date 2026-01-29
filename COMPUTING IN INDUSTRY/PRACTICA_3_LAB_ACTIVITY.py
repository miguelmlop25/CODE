import numpy as np
import matplotlib.pyplot as plt
from scipy.fft import fft
from scipy.signal import butter, filtfilt, freqz
import serial
import time
 
# Configuración serial
try:
    ser = serial.Serial('COM5', 115200, timeout=1)
    time.sleep(2)
    print("Conectado exitosamente al serial")
except serial.SerialException as e:
    print(f"Error al abrir el puerto serial: {e}")
    exit()

def adquirir_senal(muestras=20000):
    """Adquiere señal desde Arduino"""
    ser.write(b's')
    datos = []
    tiempo_inicio = time.time()
    
    for i in range(muestras):
        try:
            linea = ser.readline().decode("ascii", errors="ignore").strip()
            if linea:
                valor = int(linea)
                if 0 <= valor <= 1023:
                    datos.append(valor)
                else:
                    datos.append(512)
            else:
                datos.append(512)
        except (ValueError, TypeError):
            datos.append(512)
    
    tiempo_fin = time.time()
    duracion_real = tiempo_fin - tiempo_inicio
    
    if duracion_real > 0:
        fs_real = len(datos) / duracion_real
    else:
        fs_real = 10000

    return np.array(datos), fs_real

def disenar_filtro_butterworth_pasabajo(frecuencia_corte, fs, orden=6):
    """Diseña un filtro Butterworth paso bajo"""
    nyquist = 0.5 * fs
    frecuencia_normalizada = frecuencia_corte / nyquist
    b, a = butter(orden, frecuencia_normalizada, btype='low', analog=False)
    return b, a

def aplicar_filtro(datos, b, a):
    """Aplica el filtro a la señal (bidireccional, sin desfase)"""
    return filtfilt(b, a, datos)

def calcular_fft(senal, fs):
    """Calcula la FFT con ventana Blackman"""
    n = len(senal)
    if n == 0:
        return np.array([]), np.array([])
    ventana = np.blackman(n)
    senal_ventaneada = senal * ventana
    resultado_fft = fft(senal_ventaneada)
    frecuencias = np.fft.fftfreq(n, 1 / fs)
    magnitud = np.abs(resultado_fft) / n * 2
    return frecuencias[frecuencias >= 0], magnitud[frecuencias >= 0]

def encontrar_picos(frecuencias, magnitudes, altura_minima=0.01):
    """Encuentra los picos principales en el espectro"""
    picos = []
    if len(magnitudes) < 3:
        return []
    for i in range(1, len(magnitudes)-1):
        if (magnitudes[i] > magnitudes[i-1] and 
            magnitudes[i] > magnitudes[i+1] and 
            magnitudes[i] > altura_minima and
            frecuencias[i] > 50):
            picos.append((frecuencias[i], magnitudes[i]))
    return sorted(picos, key=lambda x: x[1], reverse=True)[:5]

# === PROGRAMA PRINCIPAL ===
senal_cruda, fs_real = adquirir_senal(muestras=20000)

if len(senal_cruda) == 0:
    ser.close()
    exit()

fs = fs_real
if fs == 0:
    ser.close()
    exit()

# Centrar la señal (eliminar componente DC)
senal_centrada = senal_cruda - np.mean(senal_cruda)

# Calcular FFT de la señal original
frecuencias_cruda, magnitud_cruda = calcular_fft(senal_centrada, fs=fs)

# Encontrar frecuencias principales
picos_cruda = encontrar_picos(frecuencias_cruda, magnitud_cruda)

if picos_cruda:
    frecuencia_principal, amplitud_principal = picos_cruda[0]
    
    # Configuración del filtro
    frecuencia_corte = 500
    orden = 6
    
    # Diseñar y aplicar filtro
    b, a = disenar_filtro_butterworth_pasabajo(frecuencia_corte=frecuencia_corte, fs=fs, orden=orden)
    senal_filtrada_centrada = aplicar_filtro(senal_centrada, b, a)
    
    # Calcular FFT de señal filtrada
    frecuencias_filtrada, magnitud_filtrada = calcular_fft(senal_filtrada_centrada, fs=fs)
    
    # Encontrar picos en señal filtrada
    picos_filtrada = encontrar_picos(frecuencias_filtrada, magnitud_filtrada)
    
    # === GRÁFICAS ===
    fig = plt.figure(figsize=(16, 10))
    
    # 1. Señal original en el tiempo
    ax1 = plt.subplot(2, 3, 1)
    eje_tiempo = np.arange(len(senal_cruda)) / fs
    plt.plot(eje_tiempo[:2000], senal_cruda[:2000], color='blue', linewidth=0.8)
    plt.title("Señal Original - Dominio del Tiempo", fontsize=13, fontweight='bold')
    plt.xlabel("Tiempo (s)", fontsize=11)
    plt.ylabel("Valor ADC", fontsize=11)
    plt.grid(True, alpha=0.3)
    plt.ylim(0, 1023)
    
    # Añadir cuadro con frecuencia
    if picos_cruda:
        plt.text(0.02, 0.98, f'Frecuencia: {picos_cruda[0][0]:.1f} Hz', 
                 transform=ax1.transAxes,
                 bbox=dict(boxstyle='round', facecolor='yellow', alpha=0.9),
                 verticalalignment='top', fontsize=11, fontweight='bold')
    
    # 2. Señal filtrada en el tiempo
    ax2 = plt.subplot(2, 3, 2)
    senal_filtrada = senal_filtrada_centrada + np.mean(senal_cruda)
    plt.plot(eje_tiempo[:2000], senal_filtrada[:2000], color='red', linewidth=0.8)
    plt.title(f"Señal Filtrada - Corte: {frecuencia_corte} Hz", fontsize=13, fontweight='bold')
    plt.xlabel("Tiempo (s)", fontsize=11)
    plt.ylabel("Valor ADC", fontsize=11)
    plt.grid(True, alpha=0.3)
    plt.ylim(0, 1023)
    
    # Añadir cuadro con frecuencia
    if picos_filtrada:
        plt.text(0.02, 0.98, f'Frecuencia: {picos_filtrada[0][0]:.1f} Hz', 
                 transform=ax2.transAxes,
                 bbox=dict(boxstyle='round', facecolor='yellow', alpha=0.9),
                 verticalalignment='top', fontsize=11, fontweight='bold')
    else:
        plt.text(0.02, 0.98, 'Frecuencia: -- Hz', 
                 transform=ax2.transAxes,
                 bbox=dict(boxstyle='round', facecolor='yellow', alpha=0.9),
                 verticalalignment='top', fontsize=11, fontweight='bold')
    
    # 3. FFT señal original
    ax3 = plt.subplot(2, 3, 3)
    plt.plot(frecuencias_cruda, magnitud_cruda, color='blue', linewidth=1.2, label='Espectro original')
    
    plt.title("Espectro de Frecuencia - Señal Original", fontsize=13, fontweight='bold')
    plt.xlabel("Frecuencia (Hz)", fontsize=11)
    plt.ylabel("Magnitud (FFT)", fontsize=11)
    plt.xlim(0, 4000)
    plt.xticks([0, 500, 1000, 1500, 2000, 2500, 3000, 3500, 4000])
    plt.axvline(frecuencia_corte, color='green', linestyle='--', linewidth=2, 
                alpha=0.7, label=f'Fc = {frecuencia_corte} Hz')
    plt.legend(loc='upper right')
    plt.grid(True, alpha=0.3)
    
    # Añadir cuadro con info
    if picos_cruda:
        texto_info = f'Frecuencia Principal:\n{picos_cruda[0][0]:.1f} Hz\nMagnitud: {picos_cruda[0][1]:.3f}'
        plt.text(0.02, 0.98, texto_info, transform=ax3.transAxes,
                 bbox=dict(boxstyle='round', facecolor='lime', alpha=0.9),
                 verticalalignment='top', fontsize=10, fontweight='bold')
    
    # 4. FFT señal filtrada
    ax4 = plt.subplot(2, 3, 4)
    plt.plot(frecuencias_filtrada, magnitud_filtrada, color='red', linewidth=1.2, label='Espectro filtrado')
    
    plt.axvline(frecuencia_corte, color='green', linestyle='--', linewidth=2, 
                alpha=0.7, label=f'Fc = {frecuencia_corte} Hz')
    
    plt.title("Espectro de Frecuencia - Señal Filtrada", fontsize=13, fontweight='bold')
    plt.xlabel("Frecuencia (Hz)", fontsize=11)
    plt.ylabel("Magnitud (FFT)", fontsize=11)
    plt.xlim(0, 4000)
    plt.xticks([0, 500, 1000, 1500, 2000, 2500, 3000, 3500, 4000])
    plt.legend(loc='upper right')
    plt.grid(True, alpha=0.3)
    
    # Añadir cuadro con info
    if picos_filtrada:
        texto_info = f'Frecuencia Principal:\n{picos_filtrada[0][0]:.1f} Hz\nMagnitud: {picos_filtrada[0][1]:.3f}'
        plt.text(0.02, 0.98, texto_info, transform=ax4.transAxes,
                 bbox=dict(boxstyle='round', facecolor='lime', alpha=0.9),
                 verticalalignment='top', fontsize=10, fontweight='bold')
    else:
        plt.text(0.02, 0.98, 'Frecuencia Principal:\n-- Hz\n(Filtrada)', 
                 transform=ax4.transAxes,
                 bbox=dict(boxstyle='round', facecolor='lime', alpha=0.9),
                 verticalalignment='top', fontsize=10, fontweight='bold')
    
    # 5. Respuesta en Frecuencia del Filtro Butterworth
    ax5 = plt.subplot(2, 3, 5)
    w, h = freqz(b, a, worN=2000, fs=fs)
    plt.plot(w, 20 * np.log10(np.abs(h) + 1e-10), color='red', linewidth=2)
    plt.axvline(frecuencia_corte, color='black', linestyle='--', alpha=0.7, 
                linewidth=2, label=f'Corte: {frecuencia_corte} Hz')
    plt.axhline(-3, color='gray', linestyle=':', alpha=0.7, linewidth=1.5, label='-3 dB')
    plt.title("Respuesta en Frecuencia del Filtro Butterworth", fontsize=13, fontweight='bold')
    plt.xlabel("Frecuencia (Hz)", fontsize=11)
    plt.ylabel("Ganancia (dB)", fontsize=11)
    plt.xlim(0, 4000)
    plt.xticks([0, 500, 1000, 1500, 2000, 2500, 3000, 3500, 4000])
    plt.ylim(-80, 5)
    plt.legend(loc='upper right')
    plt.grid(True, alpha=0.3)
    
    plt.tight_layout()
    
    # Guardar gráfica
    nombre_archivo = f'analisis_audio_{int(time.time())}.png'
    plt.savefig(nombre_archivo, dpi=300, bbox_inches='tight')
    
    plt.show()

ser.close()