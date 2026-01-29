import serial
import matplotlib.pyplot as plt
import matplotlib.animation as animation
import csv
import time

# Configuración del puerto serial
serial_port = 'COM5'  # Ajusta a tu puerto
baud_rate = 115200

# Crear la conexión serial
ser = serial.Serial(serial_port, baud_rate, timeout=1)

# Inicializar listas para los datos
times = []  # Tiempo (s)
temperatures = []  # Temperatura (°C)

# Abrir archivo CSV en modo escritura
csv_filename = 'step_test.csv'
with open(csv_filename, mode='w', newline='') as csvfile:
    csv_writer = csv.writer(csvfile)
    csv_writer.writerow(['Tiempo (s)', 'Temperatura (°C)'])  # Encabezado

# Configurar la figura con dos subtramas (detalles arriba, gráfica abajo)
fig = plt.figure(figsize=(10, 6))
gs = fig.add_gridspec(2, 1, height_ratios=[1, 4])  # 1 parte para detalles, 4 para gráfica

# Subtrama para detalles (arriba)
ax_details = fig.add_subplot(gs[0])
ax_details.axis('off')  # Ocultar ejes

# Subtrama para la gráfica (abajo)
ax = fig.add_subplot(gs[1])
line_temp, = ax.plot(times, temperatures, label='Temperatura (°C)')

def update_data(frame):
    if ser.in_waiting:
        line_data = ser.readline().decode('utf-8').strip()
        if line_data and ',' in line_data:  # Datos válidos como "Tiempo,Temp"
            try:
                t, temp = map(float, line_data.split(','))
                times.append(t)
                temperatures.append(temp)
                
                # Guardar en CSV
                with open(csv_filename, mode='a', newline='') as csvfile:
                    csv_writer = csv.writer(csvfile)
                    csv_writer.writerow([t, temp])
                
                # Limitar a los últimos 100 datos para la gráfica
                if len(times) > 100:
                    times.pop(0)
                    temperatures.pop(0)
                
                # Actualizar la gráfica
                line_temp.set_data(times, temperatures)
                ax.relim()
                ax.autoscale_view()
                
                # Actualizar detalles en subtrama superior
                if temperatures:
                    ax_details.clear()
                    ax_details.text(0.5, 0.5, f'Tiempo Actual: {times[-1]:.1f} s\n'
                                               f'Temperatura Actual: {temperatures[-1]:.2f} °C',
                                    horizontalalignment='center',
                                    verticalalignment='center',
                                    bbox=dict(boxstyle='round', facecolor='white', alpha=0.8))
            except (ValueError, IndexError):
                pass  # Ignorar líneas inválidas (ej. mensajes iniciales)
    return line_temp,

# Configuración de la animación
ani = animation.FuncAnimation(fig, update_data, interval=50)  # Actualiza cada 50ms

# Configuración de los ejes de la gráfica principal
ax.set_xlabel('Tiempo (s)')
ax.set_ylabel('Temperatura (°C)')
ax.legend(loc='upper left')
plt.title('Curva de Reacción del Proceso (Step Test Open-Loop)')

plt.tight_layout()
plt.show()

# Cerrar el puerto serial al finalizar
ser.close()