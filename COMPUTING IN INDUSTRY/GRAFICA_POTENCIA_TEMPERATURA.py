# RELACION ENTRE POTENCIA Y TEMPERATURA

import matplotlib.pyplot as plt
import numpy as np

# --- Datos extraídos de la tabla ---

# Temperatura medida por el sensor en grados Celsius
temperatura_sensor = [20.51, 26.48, 33.69, 41.02, 48.83, 59.08, 66.8, 75.20, 85.47, 93.26, 101.7]

# Voltaje en Volts

voltaje = [0.32, 0.9, 1.63, 2.30, 2.93, 3.53, 3.90, 4.77, 5.51, 6.16, 6.46]


# Corriente en Amperes
corriente = [0.01, 0.08, 0.18, 0.25, 0.32, 0.38, 0.42, 0.51, 0.59, 0.65, 0.68]


# --- Cálculo de la Potencia ---
# Potencia (W) = Voltaje (V) * Corriente (A)
# Usamos numpy para multiplicar las listas elemento por elemento de forma sencilla
potencia = np.multiply(voltaje, corriente)


# --- Creación de la Gráfica ---

# Crea la figura y los ejes para el gráfico
plt.figure(figsize=(10, 6))

# Crea el gráfico de dispersión (puntos)
plt.scatter(potencia, temperatura_sensor, color='red', marker='o')

# Añade títulos y etiquetas para mayor claridad
plt.title('Relación entre Potencia y Temperatura del Sensor', fontsize=16)
plt.xlabel('Potencia (Watts)', fontsize=12)
plt.ylabel('Temperatura del Sensor (°C)', fontsize=12)

# Añade una cuadrícula para facilitar la lectura de los valores
plt.grid(True)

# Muestra la gráfica generada
plt.show()