import numpy as np
from sklearn.neural_network import MLPRegressor
from sklearn.metrics import mean_absolute_percentage_error

# Datos de entrenamiento
X_train = np.array([[1, 1, 1], [0.5, 0.666666667, 0.142857143], [0, 1, 0.285714286],
                    [0, 0.8, 0.714285714], [0.5, 0, 0.571428571], [0, 0.333333333, 1],
                    [0, 0.666666667, 0.571428571], [0.5, 1, 0.142857143], [1, 0, 0.571428571]])

y_train = np.array([12.966, 1.59, 22.908, 2.31, 24.966, 26.832, 23.632, 1.43, 20.966])

# Datos de validación
X_val = np.array([[1, 0, 1], [1, 0.666666667, 1], [1, 0.666666667, 0.142857143],
                  [0, 0.666666667, 0.142857143], [0, 0.666666667, 1], [1, 0, 0.142857143],
                  [0.5, 0.333333333, 0.571428571], [0, 0, 0.142857143], [0, 0.333333333, 1],
                  [0, 0.333333333, 0.571428571], [1, 0.333333333, 0.571428571],
                  [0, 0.466666667, 0.342857143], [1, 0.2, 0.142857143], [1, 0.333333333, 0]])

y_val = np.array([2.243, 13.634, 1.33, 23.617, 2.27, 18.984, 1.79, 38.433, 34.157,
                  3.03, 1.51, 3.29, 2.25, 2.15])

# Crear y entrenar la red neuronal
model = MLPRegressor(hidden_layer_sizes=(100, 100), activation='relu', random_state=42)
model.fit(X_train, y_train)

# Realizar predicciones en los datos de validación
y_pred = model.predict(X_val)

# Calcular el error MAPE
mape = mean_absolute_percentage_error(y_val, y_pred)
print("MAPE:", mape)

# Graficar los resultados
import matplotlib.pyplot as plt

plt.plot(range(len(y_val)), y_val, label='Real')
plt.plot(range(len(y_pred)), y_pred, label='Predicción')
plt.xlabel('Muestras')
plt.ylabel('DOC')
plt.legend()
plt.show()

