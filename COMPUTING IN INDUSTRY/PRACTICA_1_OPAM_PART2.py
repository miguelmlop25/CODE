# Filtro pasa baja con señal de 100 Hz y 1 KHz

import serial
import matplotlib.pyplot as plt
import numpy as np
from scipy.signal import butter, filtfilt

# Configuración serial
arduino = serial.Serial('COM5', 115200, timeout=1)
data = []
archivo = open("datos.txt", 'w')

# Leer 300 muestras
while len(data) < 300:
    if arduino.in_waiting > 0:
        line = arduino.readline().decode('utf-8').strip()
        try:
            value = int(line)
            archivo.write(f"{value}\n")
            data.append(value)
        except ValueError:
            continue

arduino.close()
archivo.close()

# Convertir a voltaje (Arduino Uno: 10 bits, 5V)
voltajes = [valor * (5.0 / 1023.0) for valor in data]

# Frecuencia de muestreo
fs = 10000  # 10 kHz

# Diseñar filtro digital pasa bajas (frecuencia de corte 150 Hz)
nyquist = 0.5 * fs
cutoff = 150  # Frecuencia de corte en Hz
normal_cutoff = cutoff / nyquist

# Usar filtro Butterworth de 4to orden
b, a = butter(4, normal_cutoff, btype='low', analog=False)

# Aplicar filtro
filtered_voltajes = filtfilt(b, a, voltajes)

# Crear array de tiempo para el eje X (en milisegundos)
tiempo = np.arange(0, len(voltajes) * 0.1, 0.1)  # 0.1 ms por muestra (10 kHz)

# Graficar
plt.style.use('dark_background')
plt.figure(figsize=(12, 8))

# Graficar ambas señales superpuestas
muestras_a_graficar = 300  # Mostrar todas las muestras

plt.plot(tiempo[:muestras_a_graficar], voltajes[:muestras_a_graficar], 
         color='cyan', linewidth=1.5, label='Señal Original (100 Hz + 1 kHz)')
plt.plot(tiempo[:muestras_a_graficar], filtered_voltajes[:muestras_a_graficar], 
         color='yellow', linewidth=2, label='Señal Filtrada (Pasa Bajas)')

plt.title("Comparación: Señal Original vs Señal Filtrada")
plt.xlabel("Tiempo (ms)")
plt.ylabel("Voltaje (V)")
plt.grid(True, alpha=0.3)
plt.legend(loc='upper right')
plt.tight_layout()
plt.show()

# Gráfica adicional para mostrar solo los primeros 3 ciclos
muestras_por_ciclo_100hz = 100  # 10 kHz / 100 Hz = 100 muestras/ciclo
muestras_3_ciclos = 3 * muestras_por_ciclo_100hz

plt.figure(figsize=(12, 6))
plt.plot(tiempo[:muestras_3_ciclos], voltajes[:muestras_3_ciclos], 
         color='cyan', linewidth=1.5, label='Señal Original (100 Hz + 1 kHz)')
plt.plot(tiempo[:muestras_3_ciclos], filtered_voltajes[:muestras_3_ciclos], 
         color='yellow', linewidth=2, label='Señal Filtrada (Pasa Bajas)')

plt.title("Comparación: Primeros 3 Ciclos (30 ms)")
plt.xlabel("Tiempo (ms)")
plt.ylabel("Voltaje (V)")
plt.grid(True, alpha=0.3)
plt.legend(loc='upper right')
plt.tight_layout()
plt.show()