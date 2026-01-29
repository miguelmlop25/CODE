import serial
import matplotlib.pyplot as plt
import matplotlib.animation as animation
import csv

# Configuración del puerto serial
serial_port = 'COM5'  # Ajusta a tu puerto si es necesario
baud_rate = 115200

# Crear la conexión serial
ser = serial.Serial(serial_port, baud_rate)

# Inicializar listas para los datos
temperatures = []
duty_cycles = []

# Setpoint fijo (ajusta aquí si cambias en Arduino)
setpoint = 80.0

# Abrir archivo CSV en modo escritura
csv_filename = 'pd_control.csv'
with open(csv_filename, mode='w', newline='') as csvfile:
    csv_writer = csv.writer(csvfile)
    csv_writer.writerow(['Tiempo (muestras)', 'Duty Cycle (%)', 'Temperatura (°C)', 'Error (°C)'])  # Encabezado

# Configurar la figura con dos subtramas (detalles arriba, gráfica abajo)
fig = plt.figure(figsize=(10, 6))
gs = fig.add_gridspec(2, 1, height_ratios=[1, 4])  # 1 parte para detalles, 4 para gráfica

# Subtrama para detalles (arriba)
ax_details = fig.add_subplot(gs[0])
ax_details.axis('off')  # Ocultar ejes

# Subtrama para la gráfica (abajo)
ax = fig.add_subplot(gs[1])
line_temp, = ax.plot(temperatures, label='Temperatura (°C)', color='b')
ax2 = ax.twinx()
line_duty, = ax2.plot(duty_cycles, label='Duty Cycle (%)', color='r')

def update_data(frame):
    if ser.in_waiting:
        line_data = ser.readline().decode('utf-8').strip()
        try:
            if ',' in line_data and not line_data.startswith('Setpoint:'):  # Datos válidos: "duty,temp"
                duty, temp = map(float, line_data.split(','))
                temperatures.append(temp)
                duty_cycles.append(duty)
                
                # Calcular error
                error = setpoint - temp
                
                # Guardar en CSV
                with open(csv_filename, mode='a', newline='') as csvfile:
                    csv_writer = csv.writer(csvfile)
                    csv_writer.writerow([len(temperatures), duty, temp, error])
                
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
                
                # Actualizar detalles en subtrama superior
                if duty_cycles and temperatures:
                    ax_details.clear()
                    ax_details.text(0.5, 0.5, f'Setpoint: {setpoint:.1f}°C\n'
                                               f'Ciclo de Trabajo: {duty_cycles[-1]:.1f}%\n'
                                               f'Temperatura: {temperatures[-1]:.2f} °C\n'
                                               f'Error: {error:.2f} °C',
                                    horizontalalignment='center',
                                    verticalalignment='center',
                                    bbox=dict(boxstyle='round', facecolor='white', alpha=0.8))
        except (ValueError, IndexError):
            pass  # Ignorar líneas inválidas (ej. mensajes de detalles)
    return line_temp, line_duty

# Configuración de la animación
ani = animation.FuncAnimation(fig, update_data, interval=50)

# Configuración de los ejes de la gráfica principal
ax.set_xlabel('Tiempo (muestras)')
ax.set_ylabel('Temperatura (°C)', color='b')
ax2.set_ylabel('Duty Cycle (%)', color='r')
ax.legend(loc='upper left')
ax2.legend(loc='upper right')
plt.title('Controlador PD: Temperatura y Duty Cycle en Tiempo Real')

plt.tight_layout()  # Ajustar el layout para evitar superposiciones
plt.show()

# Cerrar el puerto serial al finalizar
ser.close()