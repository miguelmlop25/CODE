import serial
import time
import matplotlib.pyplot as plt
import matplotlib.animation as animation
from collections import deque
import numpy as np

# --- CONFIGURACIÓN ---
SERIAL_PORT = 'COM5'  # Cambia al puerto de tu Arduino
BAUD_RATE = 115200
MAX_POINTS = 500
DETECTION_THRESHOLD = 10.0
ADC_TO_VOLT = 5.0 / 1023.0  # Conversión de ADC a Voltios (ajusta según tu circuito)

connection_alive = True
alert_shown = False
last_alive_time = time.perf_counter()

voltage_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
current_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
timestamps = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)  # <-- NUEVO: timestamps por muestra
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
fig.suptitle('Monitor de Voltaje y Corriente (Alta Velocidad y Fidelidad)', fontsize=16)

ax1.set_ylabel('Voltaje (ADC 0-1023)')
ax1.set_ylim(-10, 1034)
ax1.set_xlim(0, MAX_POINTS)
line1, = ax1.plot(x_axis, voltage_data, 'r-', label='Voltaje', lw=1)
ax1.legend(loc='upper right')
ax1.grid(True)

ax2.set_ylabel('Corriente (ADC 0-1023)')
ax2.set_ylim(-10, 1034)
ax2.set_xlim(0, MAX_POINTS)
line2, = ax2.plot(x_axis, current_data, 'b-', label='Corriente', lw=1)
ax2.legend(loc='upper right')
ax2.grid(True)
ax2.set_xlabel(f'Ventana de Muestras (Últimos {MAX_POINTS} puntos)')

# --- Texto de alerta ---
alert_text = ax1.text(0.5, 0.5, '', transform=ax1.transAxes,
                      ha='center', va='center', fontsize=18,
                      color='red', bbox=dict(facecolor='white', alpha=0.8))

# --- Cuadro informativo para Vrms, Vpico-pico y Frecuencia ---
info_text = ax1.text(0.02, 0.95, '', transform=ax1.transAxes, fontsize=12,
                     verticalalignment='top', bbox=dict(facecolor='white', alpha=0.7, boxstyle='round'))

# --- FUNCIÓN PARA CALCULAR FRECUENCIA usando timestamps y cruces positivos por la media ---
def calcular_frecuencia_con_timestamps(volts, times):
    """
    Detecta cruces positivos por la media y calcula frecuencia usando los timestamps reales.
    volts: ndarray de valores en voltios
    times: ndarray de timestamps (segundos) alineados con volts
    """
    if len(volts) < 3:
        return 0.0

    mean_val = np.mean(volts)
    sig = volts - mean_val

    # Detectar cruces positivos: paso de <=0 a >0
    pos_crossings = np.where((sig[1:] > 0) & (sig[:-1] <= 0))[0]

    if len(pos_crossings) < 2:
        return 0.0

    # Mapear índices de crossings a tiempos (usamos index+1 porque el cruce lo detectamos al elemento i+1)
    crossing_times = np.array(times)[pos_crossings + 1]

    # Periodos entre cruces positivos consecutivos
    periods = np.diff(crossing_times)

    # Filtrar periodos no razonables (evita outliers extremos)
    periods = periods[(periods > 0.0001) & (periods < 1.0)]  # entre 0.1 ms y 1 s (ajusta si necesario)

    if len(periods) == 0:
        return 0.0

    mean_period = np.mean(periods)
    if mean_period <= 0:
        return 0.0

    freq = 1.0 / mean_period
    return freq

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
                voltage_data.append(v_adc)
                current_data.append(c_adc)
                timestamps.append(time.perf_counter())  # <-- registro de tiempo por muestra
                puntos_agregados += 1
    except (ValueError, serial.SerialException, UnicodeDecodeError, TypeError):
        pass

    if puntos_agregados > 0:
        line1.set_ydata(voltage_data)
        line2.set_ydata(current_data)

        # --- LÓGICA DE DETECCIÓN DE SEÑAL ---
        current_std_dev = np.std(voltage_data)
        if current_std_dev > DETECTION_THRESHOLD:
            if not connection_alive:
                print("--- CONEXIÓN RESTAURADA ---")
                alert_text.set_text("")
            connection_alive = True
            alert_shown = False
            last_alive_time = time.perf_counter()
        else:
            if connection_alive:
                connection_alive = False
            if not alert_shown:
                disconnection_time = time.perf_counter()
                detection_delay_ms = (disconnection_time - last_alive_time) * 1000
                alerta_msg = f"¡CONEXIÓN PERDIDA!\nTiempo de detección: {detection_delay_ms:.2f} ms"
                print(alerta_msg)
                alert_text.set_text(alerta_msg)
                alert_shown = True

        # --- CÁLCULO DE PARÁMETROS ELÉCTRICOS ---
        volts = np.array(voltage_data) * ADC_TO_VOLT
        Vrms = np.sqrt(np.mean(np.square(volts)))
        Vpico_pico = np.max(volts) - np.min(volts)

        # Estimación de frecuencia usando timestamps reales
        times_arr = np.array(timestamps)
        freq = calcular_frecuencia_con_timestamps(volts, times_arr)

        # Actualiza el recuadro de información
        info_text.set_text(
            f"V_RMS = {Vrms:.2f} V\n"
            f"V_Pico-Pico = {Vpico_pico:.2f}"
        )

    return line1, line2, alert_text, info_text

ani = animation.FuncAnimation(fig, animate, blit=True, interval=0, cache_frame_data=False)

try:
    plt.show()
finally:
    ser.close()
    print("Puerto serial cerrado. Programa terminado.")
