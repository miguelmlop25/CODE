# RELACION ENTRE VOLTAJE Y TEMPERATURA

import matplotlib.pyplot as plt

# --- Datos extraídos de la tabla ---

# Temperatura medida por el sensor en grados Celsius
temperatura_sensor = [20.51, 26.48, 33.69, 41.02, 48.83, 59.08, 66.8, 75.20, 85.47, 93.26, 101.7]

# Voltaje en Volts
voltaje = [0.32, 0.9, 1.63, 2.30, 2.93, 3.53, 3.90, 4.77, 5.51, 6.16, 6.46]


# --- Creación de la Gráfica ---

# Crea la figura y los ejes para el gráfico
plt.figure(figsize=(10, 6))

# Crea el gráfico de dispersión (puntos)
# Eje X: Voltaje, Eje Y: Temperatura
plt.scatter(voltaje, temperatura_sensor, color='blue', marker='x')

# Añade títulos y etiquetas para mayor claridad
plt.title('Relación entre Voltaje y Temperatura del Sensor', fontsize=16)
plt.xlabel('Voltaje (V)', fontsize=12)
plt.ylabel('Temperatura del Sensor (°C)', fontsize=12)

# Añade una cuadrícula para facilitar la lectura
plt.grid(True)

# Muestra la gráfica generada
plt.show()