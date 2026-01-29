import cv2
import numpy as np

# Cargar la imagen de entrada
img = cv2.imread('C:/Users/migue/Downloads/circulos.jpg', cv2.IMREAD_GRAYSCALE)

# Aplicar desenfoque para eliminar el ruido
blur_img = cv2.medianBlur(img, 5)

# Detectar círculos usando la transformada de Hough
circles = cv2.HoughCircles(blur_img, cv2.HOUGH_GRADIENT, dp=1, minDist=50,
                           param1=50, param2=30, minRadius=5, maxRadius=100)

# Verificar si se detectaron circulos
if circles is not None:
    # Convertir los parámetros a enteros
    circles = np.round(circles[0,:]).astype("int")

    # Dibujar los círculos detectados
    for (x, y, r) in circles:
        cv2.circle(img, (x,y), r, (0,255,0), 2) # Dibujar el círculo
        cv2.circle(img, (x,y), 2, (0,0,255), 3) # Dibujar el centro del círculo

    # Mostrar la imagen con los círculos detectados
    cv2.imshow("Circulos detectados", img)
    cv2.waitKey(0)
    cv2.destroyAllWindows()

else:
    print("No se encontraron círculos en la imagen")          
