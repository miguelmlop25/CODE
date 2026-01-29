import cv2
import numpy as np

# Cargar la imagen
img = cv2.imread('C:/Users/migue/Downloads/azulcielo.jpg')

# Convertir la imagen al espacio de color HSV
hsv_img = cv2.cvtColor(img, cv2.COLOR_BGR2HSV)

# Definir los límites inferior y superior para el color azul en HSV
lower_blue = np.array([90, 50, 50])  # Matiz mínimo, Saturación mínima, Valor mínimo
upper_blue = np.array([130, 255, 255])  # Matiz máximo, Saturación máxima, Valor máximo

# Crear una máscara para detectar el color azul cielo
masking = cv2.inRange(hsv_img, lower_blue, upper_blue)

# Mostrar la imagen original y la máscara
cv2.imshow("Original Image", img)
cv2.imshow("Sky Blue Detection", masking)

# Esperar a que se presione una tecla y cerrar las ventanas
cv2.waitKey(0)
cv2.destroyAllWindows()
