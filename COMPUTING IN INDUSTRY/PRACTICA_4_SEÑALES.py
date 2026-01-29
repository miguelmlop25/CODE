import serial
import time
import matplotlib.pyplot as plt
import matplotlib.animation as animation
from collections import deque
import numpy as np

# --- CONFIGURACIÓN ---
SERIAL_PORT = 'COM5'
BAUD_RATE = 115200
MAX_POINTS = 500

# Umbral en unidades ADC original (se convertirá a V más abajo)
DETECTION_THRESHOLD = 10.0

# Escalas ajustadas:
ADC_MAX = 1023.0
VOLTAGE_SCALE = 72.0 / ADC_MAX      # V por unidad ADC
CURRENT_SCALE = 0.8 / ADC_MAX       # A por unidad ADC

connection_alive = True
alert_shown = False
last_alive_time = time.perf_counter()

# Ahora guardamos los valores ya en unidades físicas (V y A), NO centrados.
voltage_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
current_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
timestamps = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
x_axis = list(range(MAX_POINTS))

print(f"Intentando conectar al puerto {SERIAL_PORT} a {BAUD_RATE} baudios...")

try:
    ser = serial.Serial(SERIAL_PORT, BAUD_RATE, timeout=0.1)
    time.sleep(2)
    ser.flushInput()
    print("Conexión exitosa. Iniciando gráfica...")
except serial.SerialException as e:
    print(f"Error: No se pudo abrir el puerto serial {SERIAL_PORT}.")
    print(f"Detalle: {e}")
    exit()

# --- CONFIGURACIÓN DE GRÁFICA ---
fig, (ax1, ax2) = plt.subplots(2, 1, figsize=(12, 8), sharex=True)
fig.suptitle('Monitor de Voltaje y Corriente (Sin Offset - Escala Real)', fontsize=16)

# Ejes en unidades reales
ax1.set_ylabel('Voltaje (V)')
ax1.set_ylim(-18, 18)
ax1.set_xlim(0, MAX_POINTS)
line1, = ax1.plot(x_axis, np.zeros(MAX_POINTS), 'r-', label='Voltaje (centro eliminado)', lw=1)
ax1.legend(loc='upper right')
ax1.grid(True)

ax2.set_ylabel('Corriente (A)')
ax2.set_ylim(-0.05, 0.8)
ax2.set_xlim(0, MAX_POINTS)
line2, = ax2.plot(x_axis, np.zeros(MAX_POINTS), 'b-', label='Corriente (centro eliminado)', lw=1)
ax2.legend(loc='upper right')
ax2.grid(True)
ax2.set_xlabel(f'Ventana de Muestras (Últimos {MAX_POINTS} puntos)')

# --- Texto de alerta ---
alert_text = ax1.text(0.5, 0.5, '', transform=ax1.transAxes,
                      ha='center', va='center', fontsize=18,
                      color='red', bbox=dict(facecolor='white', alpha=0.8))

# --- Cuadro informativo ---
info_text = ax1.text(0.02, 0.95, '', transform=ax1.transAxes, fontsize=12,
                     verticalalignment='top', bbox=dict(facecolor='white', alpha=0.7, boxstyle='round'))


# --- FUNCIÓN PARA CALCULAR FRECUENCIA ---
def calcular_frecuencia_con_timestamps(volts_centered, times):
    # volts_centered: ndarray ya con offset eliminado (promedio 0)
    if len(volts_centered) < 3:
        return 0.0

    mean_val = np.mean(volts_centered)  # debería estar cerca de 0
    sig = volts_centered - mean_val
    pos_crossings = np.where((sig[1:] > 0) & (sig[:-1] <= 0))[0]

    if len(pos_crossings) < 2:
        return 0.0

    crossing_times = np.array(times)[pos_crossings + 1]
    periods = np.diff(crossing_times)
    periods = periods[(periods > 0.0001) & (periods < 1.0)]

    if len(periods) == 0:
        return 0.0

    mean_period = np.mean(periods)
    return 1.0 / mean_period if mean_period > 0 else 0.0


# --- ANIMACIÓN PRINCIPAL ---
def animate(i):
    global connection_alive, alert_shown, last_alive_time

    puntos_agregados = 0
    try:
        while ser.in_waiting > 0:
            line = ser.readline().decode('utf-8').strip()
            if line and ',' in line:
                v_str, c_str = line.split(',')
                v_adc = int(v_str)
                c_adc = int(c_str)

                # --- APLICAR ESCALA (SIN RESTAR 512) ---
                # Guardamos el valor en unidades físicas tal como viene del ADC:
                v_physical = v_adc * VOLTAGE_SCALE   # ahora en V (0..rango_total)
                c_physical = c_adc * CURRENT_SCALE   # ahora en A (0..rango_total)

                # Guardamos crudo en las colas
                voltage_data.append(v_physical)
                current_data.append(c_physical)
                timestamps.append(time.perf_counter())
                puntos_agregados += 1
    except (ValueError, serial.SerialException, UnicodeDecodeError, TypeError):
        pass

    if puntos_agregados > 0:
        # Convertimos a arrays para procesar
        volts_raw = np.array(voltage_data)
        curr_raw = np.array(current_data)

        # --- QUITAR OFFSET (DC) usando la media de la ventana ---
        volts = volts_raw - np.mean(volts_raw)
        curr = curr_raw - np.mean(curr_raw)

        # Actualiza las series en la gráfica con la señal centrada (sin offset)
        line1.set_ydata(volts)
        line2.set_ydata(curr)

        # --- Detección de señal usando desviación estándar en voltios (post-centering) ---
        current_std_dev_volts = np.std(volts)
        if current_std_dev_volts > (DETECTION_THRESHOLD * VOLTAGE_SCALE):
            connection_alive = True
            alert_text.set_text("")
            alert_shown = False
            last_alive_time = time.perf_counter()
        else:
            if not alert_shown:
                alerta_msg = "¡CONEXIÓN PERDIDA!"
                alert_text.set_text(alerta_msg)
                alert_shown = True

        # --- Cálculo de parámetros sobre la señal sin offset ---
        Vrms = np.sqrt(np.mean(np.square(volts)))
        Vpico_pico = np.max(volts) - np.min(volts)

        # Frecuencia con timestamps reales (usando la señal centrada)
        freq = calcular_frecuencia_con_timestamps(volts, np.array(timestamps))

        info_text.set_text(
            f"V_RMS  = {Vrms :.2f} V\n"
            f"V_Pico-Pico = {Vpico_pico:.2f}"
            
        )

    return line1, line2, alert_text, info_text


ani = animation.FuncAnimation(fig, animate, blit=True, interval=0, cache_frame_data=False)

try:
    plt.show()
finally:
    ser.close()
    print("Puerto serial cerrado. Programa terminado.")
