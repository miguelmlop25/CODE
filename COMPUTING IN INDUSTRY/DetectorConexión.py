import serial
import time
import matplotlib.pyplot as plt
import matplotlib.animation as animation
from collections import deque
import numpy as np # NUEVO: Necesario para calcular la desviación estándar

# --- Configuración ---
# ¡IMPORTANTE! Cambia 'COM3' al puerto COM de tu Arduino
SERIAL_PORT = 'COM5' 
BAUD_RATE = 115200
# Ancho de la ventana de la gráfica (cuántos puntos mostrar)
MAX_POINTS = 500
# ---------------------

# --- NUEVA Configuración de Detección ---
# Umbral de desviación estándar (en valores ADC).
# Si la variación de la señal cae por debajo de esto, se considera "caída".
# AJUSTA ESTE VALOR si es necesario, según el ruido de tu offset.
DETECTION_THRESHOLD = 10.0 

# --- NUEVAS Variables de Estado Global ---
connection_alive = True     # Estado actual de la conexión
alert_shown = False         # Para mostrar la alerta solo una vez
last_alive_time = time.perf_counter() # Última vez que se detectó señal viva

# Colas (deque) para almacenar los datos.
voltage_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
current_data = deque([0.0] * MAX_POINTS, maxlen=MAX_POINTS)
x_axis = list(range(MAX_POINTS))

print(f"Intentando conectar al puerto {SERIAL_PORT} a {BAUD_RATE} baudios...")

try:
    # Inicializa la conexión serial
    ser = serial.Serial(SERIAL_PORT, BAUD_RATE, timeout=0.1)
    time.sleep(2) 
    ser.flushInput() # Limpia el buffer de entrada al iniciar
    print("Conexión exitosa. Iniciando gráfica...")
except serial.SerialException as e:
    print(f"Error: No se pudo abrir el puerto serial {SERIAL_PORT}.")
    print(f"Detalle: {e}")
    print("Asegúrate de que el puerto COM es correcto y el Arduino está conectado.")
    exit()

# --- Configuración de la Gráfica ---
fig, (ax1, ax2) = plt.subplots(2, 1, figsize=(12, 8), sharex=True)
fig.suptitle('Monitor de Voltaje y Corriente (Alta Velocidad y Fidelidad)', fontsize=16)

# --- Subplot de Voltaje (Ejes Estáticos) ---
ax1.set_ylabel('Voltaje (Valor ADC 0-1023)')
ax1.set_ylim(-10, 1034)
ax1.set_xlim(0, MAX_POINTS)
line1, = ax1.plot(x_axis, voltage_data, 'r-', label='Voltaje', lw=1)
ax1.legend(loc='upper right')
ax1.grid(True)

# --- Subplot de Corriente (Ejes Estáticos) ---
ax2.set_ylabel('Corriente (Valor ADC 0-1023)')
ax2.set_ylim(-10, 1034)
ax2.set_xlim(0, MAX_POINTS)
line2, = ax2.plot(x_axis, current_data, 'b-', label='Corriente', lw=1)
ax2.legend(loc='upper right')
ax2.grid(True)
ax2.set_xlabel(f'Ventana de Muestras (Últimos {MAX_POINTS} puntos)')

# --- NUEVO: Objeto de texto para la alerta ---
# Se posiciona en el centro del subplot de voltaje (ax1)
alert_text = ax1.text(0.5, 0.5, '', transform=ax1.transAxes,
                        ha='center', va='center', fontsize=18,
                        color='red', bbox=dict(facecolor='white', alpha=0.8))

# --- Función de Animación (Optimizada y con Detección) ---
def animate(i):
    # MODIFICADO: Declarar variables globales que vamos a modificar
    global connection_alive, alert_shown, last_alive_time
    
    puntos_agregados = 0
    
    try:
        # 1. BUCLE PARA VACIAR EL BUFFER
        while ser.in_waiting > 0:
            line = ser.readline().decode('utf-8').strip()
            
            # 2. PROCESA LA LÍNEA
            if line and ',' in line:
                v_str, c_str = line.split(',')
                v_adc = int(v_str)
                c_adc = int(c_str)
                
                # Añadimos CADA punto leído a la cola
                voltage_data.append(v_adc)
                current_data.append(c_adc)
                puntos_agregados += 1
                
    except (ValueError, serial.SerialException, UnicodeDecodeError, TypeError):
        # Ignora errores comunes
        pass

    # 3. ACTUALIZA LA GRÁFICA (Solo si se recibió data nueva)
    if puntos_agregados > 0:
        line1.set_ydata(voltage_data)
        line2.set_ydata(current_data)
        
        # --- 4. NUEVA: LÓGICA DE DETECCIÓN ---
        # Calcula la desviación estándar de la ventana de voltaje actual
        current_std_dev = np.std(voltage_data)
        
        if current_std_dev > DETECTION_THRESHOLD:
            # --- CONEXIÓN VIVA ---
            if not connection_alive:
                # Si estaba muerta y volvió, reinicia
                print("--- CONEXIÓN RESTAURADA ---")
                alert_text.set_text("") # Limpia la alerta
            
            connection_alive = True
            alert_shown = False # Resetea la bandera de alerta
            last_alive_time = time.perf_counter() # Actualiza el último tiempo "vivo"
            
        else:
            # --- CONEXIÓN CAÍDA (o ruido bajo) ---
            if connection_alive:
                # Si estaba viva y acaba de caer, marca como muerta
                connection_alive = False
            
            if not alert_shown:
                # Si es la primera vez que la vemos muerta, muestra alerta
                disconnection_time = time.perf_counter()
                detection_delay_ms = (disconnection_time - last_alive_time) * 1000
                
                alerta_msg = f"¡CONEXIÓN PERDIDA!\nTiempo de detección: {detection_delay_ms:.2f} ms"
                print(alerta_msg) # Muestra en consola
                alert_text.set_text(alerta_msg) # Muestra en gráfica
                
                alert_shown = True # Marca la alerta como mostrada

    # MODIFICADO: blit=True requiere que devolvamos todos los artistas actualizados
    return line1, line2, alert_text

# Inicia la animación
ani = animation.FuncAnimation(fig, animate, blit=True, interval=0, cache_frame_data=False)

try:
    plt.show() # Muestra la gráfica
finally:
    # Asegúrate de cerrar el puerto serial al cerrar la gráfica
    ser.close()
    print("Puerto serial cerrado. Programa terminado.")