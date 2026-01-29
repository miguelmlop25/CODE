# Importa la biblioteca OpenCV para el procesamiento de imágenes
import cv2

# Importa la biblioteca NumPy para operaciones numéricas, usualmente utilizada junto con OpenCV
import numpy as np

# Lee la imagen "verde.jpg" del sistema de archivos y la almacena en la variable img
img = cv2.imread('C:/Users/migue/Downloads/amarillo.jpg')

# Convierte la imagen img del espacio de color BGR (Rojo, Verde, Azul) al espacio de color 
# HSV (Matiz, Saturación, Valor) y almacena el resultado en hsv_img
hsv_img = cv2.cvtColor(img, cv2.COLOR_BGR2HSV)

# Muestra la imagen convertida al espacio de color HSV en una ventana con el título "HSV Image"
cv2.imshow("HSV Image", hsv_img)

# Define el límite inferior para la detección de amarillo en el espacio de color HSV. 
# Este valor corresponde a los límites inferiores de Matiz, Saturación y Valor
lower_yellow = np.array([20, 100, 100])

# Define el límite superior para la detección de amarillo en el espacio de color HSV. 
# Este valor corresponde a los límites superiores de Matiz, Saturación y Valor
upper_yellow = np.array([30, 255, 255])

# Crea una máscara binaria utilizando los límites de amarillo definidos anteriormente en el espacio 
# de color HSV. La máscara binaria se almacena en masking
masking = cv2.inRange(hsv_img, lower_yellow, upper_yellow)

# Muestra la máscara binaria que identifica las áreas amarillas en la imagen original en una ventana 
# con el título "Identificación_amarillo"
cv2.imshow("Identificación_amarillo", masking)

# Espera hasta que se presione una tecla (0 indica que espera indefinidamente). Esto permite que 
# las ventanas de las imágenes permanezcan abiertas hasta que el usuario presione una tecla para cerrarlas
cv2.waitKey(0)
