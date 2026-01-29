import serial
import time
import matplotlib.pyplot as plt
import matplotlib.animation as animation
from collections import deque

# --- Configuración ---
# ¡IMPORTANTE! Cambia 'COM3' al puerto COM de tu Arduino
SERIAL_PORT = 'COM5' 
BAUD_RATE = 115200
# Ancho de la ventana de la gráfica (cuántos puntos mostrar)
MAX_POINTS = 500
# ---------------------

# Colas (deque) para almacenar los datos.
# Las pre-llenamos con 0 para que la gráfica tenga el tamaño correcto desde el inicio.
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
ax1.set_ylim(-10, 1034) # Eje Y estático
ax1.set_xlim(0, MAX_POINTS) # Eje X estático
line1, = ax1.plot(x_axis, voltage_data, 'r-', label='Voltaje', lw=1) # Línea más delgada
ax1.legend(loc='upper right')
ax1.grid(True)

# --- Subplot de Corriente (Ejes Estáticos) ---
ax2.set_ylabel('Corriente (Valor ADC 0-1023)')
ax2.set_ylim(-10, 1034) # Eje Y estático
ax2.set_xlim(0, MAX_POINTS) # Eje X estático
line2, = ax2.plot(x_axis, current_data, 'b-', label='Corriente', lw=1) # Línea más delgada
ax2.legend(loc='upper right')
ax2.grid(True)
ax2.set_xlabel(f'Ventana de Muestras (Últimos {MAX_POINTS} puntos)')

# --- Función de Animación (Optimizada) ---
def animate(i):
    puntos_agregados = 0
    
    try:
        # 1. BUCLE PARA VACIAR EL BUFFER
        # Lee todas las líneas que estén esperando en el buffer
        while ser.in_waiting > 0:
            line = ser.readline().decode('utf-8').strip()
            
            # 2. PROCESA LA LÍNEA
            if line and ',' in line:
                v_str, c_str = line.split(',')
                v_adc = int(v_str)
                c_adc = int(c_str)
                
                # *** ¡LA CORRECCIÓN CLAVE! ***
                # Añadimos CADA punto leído a la cola.
                # El 'deque' se encarga automáticamente de borrar el punto
                # más viejo si se supera MAX_POINTS.
                voltage_data.append(v_adc)
                current_data.append(c_adc)
                puntos_agregados += 1
                
    except (ValueError, serial.SerialException, UnicodeDecodeError, TypeError):
        # Ignora errores comunes (datos corruptos, desconexión)
        pass

    # 3. ACTUALIZA LA GRÁFICA (Solo si se recibió data nueva)
    # Esto es más eficiente que actualizar en cada bucle
    if puntos_agregados > 0:
        line1.set_ydata(voltage_data)
        line2.set_ydata(current_data)

    # blit=True requiere que la función de animación devuelva los artistas
    return line1, line2

# Inicia la animación
# blit=True redibuja solo las líneas, no los ejes (mucho más rápido)
# interval=0 significa actualizar lo más rápido posible
ani = animation.FuncAnimation(fig, animate, blit=True, interval=0, cache_frame_data=False)

try:
    plt.show() # Muestra la gráfica
finally:
    # Asegúrate de cerrar el puerto serial al cerrar la gráfica
    ser.close()
    print("Puerto serial cerrado. Programa terminado.")