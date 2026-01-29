import numpy as np
import matplotlib.pyplot as plt
from scipy.fft import fft
from scipy.signal import butter, filtfilt, freqz
import serial
import time

# Configuración serial
ser = serial.Serial('COM5', 115200)
time.sleep(2)

def acquire_signal(samples=20000):
    """Adquiere señal desde Arduino"""
    ser.write(b's')
    data = []
    start_time = time.time()
    
    for _ in range(samples):
        try:
            line = ser.readline().decode("ascii", errors="ignore").strip()
            value = int(line)
            if 0 <= value <= 1023:
                data.append(value)
            else:
                data.append(0)
        except ValueError:
            data.append(0)
    
    end_time = time.time()
    actual_duration = end_time - start_time
    actual_fs = samples / actual_duration
    
    print(f"Tiempo de adquisición: {actual_duration:.2f} segundos")
    print(f"Frecuencia de muestreo real: {actual_fs:.0f} Hz")
    
    return np.array(data), actual_fs

def design_butterworth_lowpass(cutoff, fs, order=6):
    """Diseña un filtro Butterworth"""
    nyquist = 0.5 * fs
    normal_cutoff = cutoff / nyquist
    b, a = butter(order, normal_cutoff, btype='low', analog=False)
    return b, a

def apply_filter(data, b, a):
    """Aplica el filtro a la señal"""
    return filtfilt(b, a, data)

def compute_fft(signal, fs):
    """Calcula la FFT con ventana Hann"""
    n = len(signal)
    window = np.blackman(n)
    signal_windowed = signal * window
    fft_result = fft(signal_windowed)
    freqs = np.fft.fftfreq(n, 1 / fs)
    magnitude = np.abs(fft_result) / n * 2
    return freqs[freqs >= 0], magnitude[freqs >= 0]

def find_peaks(frequencies, magnitudes, min_height=0.01):
    """Encuentra los picos principales en el espectro"""
    peaks = []
    for i in range(1, len(magnitudes)-1):
        if (magnitudes[i] > magnitudes[i-1] and 
            magnitudes[i] > magnitudes[i+1] and 
            magnitudes[i] > min_height):
            peaks.append((frequencies[i], magnitudes[i]))
    return sorted(peaks, key=lambda x: x[1], reverse=True)[:5]  # Top 5 picos

# === PROGRAMA PRINCIPAL ===
print("Adquiriendo señal y calculando frecuencia de muestreo real...")
raw_signal, actual_fs = acquire_signal(samples=20000)

# Usar la frecuencia de muestreo real
fs = actual_fs
print(f"Usando frecuencia de muestreo: {fs:.0f} Hz")

# Centrar la señal (eliminar DC)
signal_centered = raw_signal - np.mean(raw_signal)

# Calcular FFT para encontrar la frecuencia dominante automáticamente
freqs_raw, mag_raw = compute_fft(signal_centered, fs=fs)

# Encontrar la frecuencia principal automáticamente
peaks_raw = find_peaks(freqs_raw, mag_raw)
if peaks_raw:
    main_freq, main_amp = peaks_raw[0]
    print(f"\nFrecuencia principal detectada: {main_freq:.1f} Hz")
    
    # Configurar el filtro basado en la frecuencia detectada
    cutoff_freq = 500  # Frecuencia de corte 20% arriba de la principal
    order = 6
    
    print(f"\n=== CONFIGURACIÓN AUTOMÁTICA DEL FILTRO ===")
    print(f"Frecuencia principal detectada: {main_freq:.1f} Hz")
    print(f"Frecuencia de corte del filtro: {cutoff_freq:.1f} Hz")
    print(f"Orden del filtro: {order}")
    
    # Diseñar y aplicar filtro
    b, a = design_butterworth_lowpass(cutoff=cutoff_freq, fs=fs, order=order)
    filtered_centered = apply_filter(signal_centered, b, a)
    
    # Calcular FFT de la señal filtrada
    freqs_filt, mag_filt = compute_fft(filtered_centered, fs=fs)
    
    # Encontrar picos en la señal filtrada
    peaks_filt = find_peaks(freqs_filt, mag_filt)
    
    print(f"\n=== ANÁLISIS ESPECTRAL ===")
    print("Picos en señal original:")
    for freq, amp in peaks_raw:
        print(f"  {freq:.1f} Hz - Amplitud: {amp:.4f}")
    
    print("Picos en señal filtrada:")
    for freq, amp in peaks_filt:
        print(f"  {freq:.1f} Hz - Amplitud: {amp:.4f}")
    
    # === GRÁFICAS MEJORADAS ===
    plt.figure(figsize=(14, 10))
    
    # Señal original en el tiempo
    plt.subplot(2, 3, 1)
    time_axis = np.arange(len(raw_signal)) / fs
    plt.plot(time_axis[:1000], raw_signal[:1000], color='green')
    plt.title("Señal Original - Tiempo (primeros 1000 puntos)")
    plt.xlabel("Tiempo (s)")
    plt.ylabel("Valor ADC")
    plt.grid(True, alpha=0.3)
    
    # Señal filtrada en el tiempo
    plt.subplot(2, 3, 2)
    plt.plot(time_axis[:1000], filtered_centered[:1000] + np.mean(raw_signal), color='blue')
    plt.title(f"Señal Filtrada (Butterworth {cutoff_freq:.1f}Hz)")
    plt.xlabel("Tiempo (s)")
    plt.ylabel("Valor ADC")
    plt.grid(True, alpha=0.3)
    
    # FFT señal original - ESCALA COMPLETA
    plt.subplot(2, 3, 3)
    plt.plot(freqs_raw, mag_raw, color='red', linewidth=1, label='Espectro original')
   # plt.axvline(main_freq, color='orange', linestyle='--', alpha=0.8, 
    #           label=f'Principal: {main_freq:.1f} Hz', linewidth=2)
    # Marcar picos encontrados
    for freq, amp in peaks_raw[:3]:
        plt.axvline(freq, color='red', linestyle=':', alpha=0.6, linewidth=1)
        plt.annotate(f'{freq:.0f}Hz', (freq, amp), xytext=(5, 5), 
                    textcoords='offset points', fontsize=8)
    plt.title("Espectro - Señal Original")
    plt.xlabel("Frecuencia (Hz)")
    plt.ylabel("Amplitud FFT")
    plt.xlim(0, min(5000, fs/2))
    plt.legend()
    plt.grid(True, alpha=0.3)
    
    # FFT señal filtrada - ESCALA COMPLETA
    plt.subplot(2, 3, 4)
    plt.plot(freqs_filt, mag_filt, color='purple', linewidth=1, label='Espectro filtrado')
    plt.axvline(cutoff_freq, color='black', linestyle='--', alpha=0.8, 
               label=f'Corte: {cutoff_freq:.1f}Hz', linewidth=2)
   # plt.axvline(main_freq, color='orange', linestyle='--', alpha=0.8, 
    #           label=f'Principal: {main_freq:.1f} Hz', linewidth=2)
    # Marcar picos encontrados
    for freq, amp in peaks_filt[:3]:
        plt.axvline(freq, color='purple', linestyle=':', alpha=0.6, linewidth=1)
        plt.annotate(f'{freq:.0f}Hz', (freq, amp), xytext=(5, 5), 
                    textcoords='offset points', fontsize=8)
    plt.title("Espectro - Señal Filtrada")
    plt.xlabel("Frecuencia (Hz)")
    plt.ylabel("Amplitud FFT")
    plt.xlim(0, min(5000, fs/2))
    plt.legend()
    plt.grid(True, alpha=0.3)
    
    # COMPARACIÓN DIRECTA - ZONA DE INTERÉS
    plt.subplot(2, 3, 5)
    plt.plot(freqs_raw, mag_raw, color='red', alpha=0.7, linewidth=1, label='Original')
    plt.plot(freqs_filt, mag_filt, color='blue', alpha=0.8, linewidth=1.5, label='Filtrada')
    plt.axvline(main_freq, color='orange', linestyle='--', alpha=0.8, 
               label=f'Principal: {main_freq:.1f} Hz', linewidth=2)
    plt.axvline(cutoff_freq, color='black', linestyle='--', alpha=0.6, 
               label=f'Corte: {cutoff_freq:.1f}Hz', linewidth=1)
    plt.title("Comparación - Zona de Frecuencia Principal")
    plt.xlabel("Frecuencia (Hz)")
    plt.ylabel("Amplitud FFT")
    plt.xlim(max(0, main_freq - 500), min(fs/2, main_freq + 1000))
    plt.legend()
    plt.grid(True, alpha=0.3)
    
    # Respuesta del filtro
    plt.subplot(2, 3, 6)
    w, h = freqz(b, a, worN=2000, fs=fs)
    plt.plot(w, 20 * np.log10(np.abs(h) + 1e-10), color='green', linewidth=2)
    plt.axvline(cutoff_freq, color='black', linestyle='--', alpha=0.7, label=f'Corte {cutoff_freq:.1f}Hz')
    plt.axhline(-3, color='gray', linestyle=':', alpha=0.7, label='-3 dB')
    plt.title("Respuesta del Filtro Butterworth")
    plt.xlabel("Frecuencia (Hz)")
    plt.ylabel("Ganancia (dB)")
    plt.xlim(0, min(5000, fs/2))
    plt.ylim(-60, 5)
    plt.legend()
    plt.grid(True, alpha=0.3)
    
    plt.tight_layout()
    plt.show()
    
    # Análisis de atenuación específica en la frecuencia principal
    idx_main = np.argmin(np.abs(freqs_raw - main_freq))
    original_amp = mag_raw[idx_main]
    filtered_amp = mag_filt[idx_main]
    attenuation_db = 20 * np.log10(filtered_amp / original_amp) if original_amp > 0 else -float('inf')
    
    print(f"\n=== ATENUACIÓN EN {main_freq:.1f} Hz ===")
    print(f"Amplitud original: {original_amp:.4f}")
    print(f"Amplitud filtrada: {filtered_amp:.4f}")
    print(f"Atenuación: {attenuation_db:.1f} dB")
    
    if attenuation_db < -3:
        print("✓ La señal principal está siendo atenuada (como se espera con filtro pasa-bajas)")
    else:
        print("✗ La señal principal NO está siendo atenuada suficiente")
    
else:
    print("No se detectaron picos significativos en el espectro")

# Cerrar puerto serial
ser.close()


# CODIGO YORCH