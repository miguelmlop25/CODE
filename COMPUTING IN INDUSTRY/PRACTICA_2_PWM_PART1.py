import serial
import matplotlib.pyplot as plt
import matplotlib.animation as animation
import csv

# Configuración del puerto serial
serial_port = 'COM5' 
baud_rate = 115200

# Crear la conexión serial
ser = serial.Serial(serial_port, baud_rate)

# Inicializar listas para los datos
temperatures = []
duty_cycles = []

# Abrir archivo CSV en modo escritura
csv_filename = 'lecturas_sensor.csv'
with open(csv_filename, mode='w', newline='') as csvfile:
    csv_writer = csv.writer(csvfile)
    csv_writer.writerow(['Tiempo', 'Duty Cycle', 'Temperatura'])  # Encabezado

# Configurar la figura con dos subtramas (una para detalles, otra para la gráfica)
fig = plt.figure(figsize=(10, 6))
gs = fig.add_gridspec(2, 1, height_ratios=[1, 4])  # 1 parte para detalles, 4 para gráfica

# Subtrama para detalles (arriba)
ax_details = fig.add_subplot(gs[0])
ax_details.axis('off')  # Ocultar ejes para que sea solo texto

# Subtrama para la gráfica (abajo)
ax = fig.add_subplot(gs[1])
line_temp, = ax.plot(temperatures, label='Temperatura (°C)')
ax2 = ax.twinx()
line_duty, = ax2.plot(duty_cycles, color='r', label='Duty Cycle (%)')

def update_data(frame):
    if ser.in_waiting:
        line_data = ser.readline().decode('utf-8').strip()
        try:
            if ',' in line_data:  # Datos de temperatura y duty cycle
                duty, temp = map(float, line_data.split(','))
                temperatures.append(temp)
                duty_cycles.append(duty)
            elif line_data.startswith('Duty'):  # Solo actualización de duty
                duty = float(line_data.split(',')[1])
                duty_cycles.append(duty)
                temperatures.append(temperatures[-1] if temperatures else 0)

            # Guardar datos en el archivo CSV
            with open(csv_filename, mode='a', newline='') as csvfile:
                csv_writer = csv.writer(csvfile)
                csv_writer.writerow([len(temperatures), duty_cycles[-1], temperatures[-1]])

            # Limitar a los últimos 100 datos
            if len(temperatures) > 100:
                temperatures.pop(0)
                duty_cycles.pop(0)

            # Actualizar la gráfica
            line_temp.set_data(range(len(temperatures)), temperatures)
            line_duty.set_data(range(len(duty_cycles)), duty_cycles)
            ax.relim()
            ax.autoscale_view()
            ax2.relim()
            ax2.autoscale_view()

            # Actualizar los detalles en la subtrama superior
            if duty_cycles and temperatures:
                ax_details.clear()
                ax_details.text(0.5, 0.5, f'Ciclo de Trabajo: {duty_cycles[-1]:.1f}%\n'
                                       f'Temperatura: {temperatures[-1]:.2f} °C',
                                horizontalalignment='center',
                                verticalalignment='center',
                                bbox=dict(boxstyle='round', facecolor='white', alpha=0.8))
        except (ValueError, IndexError):
            pass
    return line_temp, line_duty

# Configuración de la animación
ani = animation.FuncAnimation(fig, update_data, interval=50)

# Configuración de los ejes de la gráfica principal
ax.set_xlabel('Tiempo (muestras)')
ax.set_ylabel('Temperatura (°C)', color='b')
ax2.set_ylabel('Duty Cycle (%)', color='r')
ax.legend(loc='upper left')
ax2.legend(loc='upper right')
plt.title('Temperatura y Duty Cycle en Tiempo Real')

plt.tight_layout()  # Ajustar el layout para evitar superposiciones
plt.show()

# Cerrar el puerto serial al finalizar
ser.close()