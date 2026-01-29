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

# Umbral en unidades ADC original
DETECTION_THRESHOLD = 10.0

# Escalas ajustadas según las mediciones reales:
ADC_MAX = 1023.0
VOLTAGE_SCALE = 72.0 / ADC_MAX      # V por unidad ADC (Rango total 72 V, e.g., ±36V si centrado)
CURRENT_SCALE = 2.0 / ADC_MAX       # Rango total 2.0 A (de -1.0 A a 1.0 A)

connection_alive = True
alert_shown = False
last_alive_time = time.perf_counter()

voltage_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
current_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
timestamps = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
x_axis = list(range(MAX_POINTS))

print(f"Trying to connect to the port {SERIAL_PORT} a {BAUD_RATE} baudios...")

try:
    ser = serial.Serial(SERIAL_PORT, BAUD_RATE, timeout=0.1)
    time.sleep(2)
    ser.flushInput()
    print("Connection successful")
except serial.SerialException as e:
    print(f"Failed: Do not can open the serial port {SERIAL_PORT}.")
    print(f"Detalle: {e}")
    exit()

fig, (ax1, ax2) = plt.subplots(2, 1, figsize=(12, 8), sharex=True)
fig.suptitle('VOLTAGE AND CURRENT', fontsize=16)

# EJE DE VOLTAJE (AX1)
ax1.set_ylabel('Voltage (V)')
ax1.set_ylim(-36, 36)
ax1.set_xlim(0, MAX_POINTS)
line1, = ax1.plot(x_axis, np.zeros(MAX_POINTS), 'r-', label='Voltage (AC)', lw=1)
ax1.legend(loc='upper right')
ax1.grid(True)

# EJE DE CORRIENTE (AX2)
ax2.set_ylabel('Current (A)')
ax2.set_ylim(-1.0, 1.0)
ax2.set_xlim(0, MAX_POINTS)
line2, = ax2.plot(x_axis, np.zeros(MAX_POINTS), 'b-', label='Current', lw=1)
ax2.legend(loc='upper right')
ax2.grid(True)
ax2.set_xlabel(f'Samples (last {MAX_POINTS} points)')

# --- Textos de Información ---
alert_text = ax1.text(0.5, 0.5, '', transform=ax1.transAxes,
                      ha='center', va='center', fontsize=18,
                      color='red', bbox=dict(facecolor='white', alpha=0.8))

# Cuadro informativo de VOLTAJE
info_text = ax1.text(0.02, 0.95, '', transform=ax1.transAxes, fontsize=12,
                     verticalalignment='top', bbox=dict(facecolor='white', alpha=0.7, boxstyle='round'))

# Cuadro informativo de CORRIENTE
current_info_text = ax2.text(0.02, 0.95, '', transform=ax2.transAxes, fontsize=12,
                             verticalalignment='top', bbox=dict(facecolor='white', alpha=0.7, boxstyle='round'))

# Cuadro informativo de POTENCIA - Se coloca en la esquina derecha de AX1
power_simple_text = ax1.text(0.98, 0.95, '', transform=ax1.transAxes, fontsize=12,
                             horizontalalignment='right', verticalalignment='top',
                             bbox=dict(facecolor='lightgreen', alpha=0.7, boxstyle='round'))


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

                # --- APLICAR ESCALA ---
                v_physical = v_adc * VOLTAGE_SCALE
                c_physical = c_adc * CURRENT_SCALE

                voltage_data.append(v_physical)
                current_data.append(c_physical)
                timestamps.append(time.perf_counter())
                puntos_agregados += 1
    except (ValueError, serial.SerialException, UnicodeDecodeError, TypeError):
        pass

    if puntos_agregados > 0:
        volts_raw = np.array(voltage_data)
        curr_raw = np.array(current_data)

        # --- QUITAR OFFSET (DC) usando la media de la ventana ---
        volts = volts_raw - np.mean(volts_raw)
        curr = curr_raw - np.mean(curr_raw)

        # Actualiza las series en la gráfica con la señal centrada (sin offset)
        line1.set_ydata(volts)
        line2.set_ydata(curr)

        # --- Detección de señal ---
        current_std_dev_volts = np.std(volts)
        if current_std_dev_volts > (DETECTION_THRESHOLD * VOLTAGE_SCALE):
            connection_alive = True
            alert_text.set_text("")
            alert_shown = False
            last_alive_time = time.perf_counter()
        else:
            # Si la señal cae por debajo del umbral
            # Si acababa de caer ahora (estado previo alive), calcular los ms de detección
            if connection_alive:
                # marca como muerta y calcula el tiempo transcurrido desde la última vez viva
                connection_alive = False
                disconnection_time = time.perf_counter()
                detection_delay_ms = (disconnection_time - last_alive_time) * 1000.0
                # Guardamos el valor para mostrar si no se ha mostrado ya
            if not alert_shown:
                # Si es la primera vez que la vemos muerta, muestra alerta incluyendo ms detectados
                disconnection_time = time.perf_counter()
                detection_delay_ms = (disconnection_time - last_alive_time) * 1000.0
                alerta_msg = f"¡CONNECTION LOST!\nDeteccton time: {detection_delay_ms:.2f} ms"
                print(alerta_msg)
                alert_text.set_text(alerta_msg)
                alert_shown = True

        # --- Cálculo de parámetros de V y I ---
        Vrms = np.sqrt(np.mean(np.square(volts)))
        Vpico_pico = np.max(volts) - np.min(volts)
        Irms = np.sqrt(np.mean(np.square(curr)))
        Ipico_pico = np.max(curr) - np.min(curr)
        freq = calcular_frecuencia_con_timestamps(volts, np.array(timestamps))

        # --- CÁLCULOS DE POTENCIA ---
        P = Vrms * (Irms*7)  # V_RMS * I_RMS (Potencia)
        P_pico_pico_simulado = Vpico_pico * Ipico_pico # V_Pico-Pico * I_Pico-Pico

        corrienteRMS = (7 * Irms)
        picopicoRMS = (7 * Ipico_pico)

        # --- Cuadro de Voltaje ---
        info_text.set_text(
            f"V_RMS     = {Vrms :.2f} V\n"
            f"V_Peak-Peak = {Vpico_pico:.2f} V"
        )

        # --- Actualizar Cuadro de Corriente ---
        current_info_text.set_text(
            f"I_RMS     = {corrienteRMS :.3f} A\n"
            f"I_Peak-Peak = {picopicoRMS :.3f} A"
        )

        # --- Actualizar Cuadro de Potencia Simple ---
        power_simple_text.set_text(
            f"Power (Vrms*Irms)  = {P :.2f} VA"
        )

    return line1, line2, alert_text, info_text, current_info_text, power_simple_text

ani = animation.FuncAnimation(fig, animate, blit=True, interval=0, cache_frame_data=False)

try:
    plt.show()
finally:
    ser.close()
    print("Port serial closed. Program finished.")


    # ESTE ES EL FINAL
