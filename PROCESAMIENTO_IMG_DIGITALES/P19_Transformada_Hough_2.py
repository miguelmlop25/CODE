import cv2
import numpy as np

# Cargar la imagen de entrada
img = cv2.imread('C:/Users/migue/Downloads/cuadros.png', cv2.IMREAD_GRAYSCALE)

# Aplicar el detector de bordes Canny para resaltar las características de la imagen
edges = cv2.Canny(img, 50, 150, apertureSize=3)

# Aplicar la transformada de Hough para detectar líneas
lines = cv2.HoughLines(edges, rho=1, theta=np.pi/180, threshold=150)

# Dibuja las líneas detectadas sobre una imagen en blanco
lines_img = np.zeros_like(img)
if lines is not None:
    for line in lines:
        rho, theta = line[0]
        a = np.cos(theta)
        b = np.sin(theta)
        x0 = a * rho
        y0 = b * rho
        x1 = int(x0 + 1000 * (-b))
        y1 = int(y0 + 1000 * (a))
        x2 = int(x0 - 1000 * (-b))
        y2 = int(y0 - 1000 * (a))
        cv2.line(lines_img, (x1, y1), (x2, y2), (255, 0, 0),2) #

# Mostrar las imágenes
cv2.imshow("Original image", img)
cv2.imshow("Edges", edges)
cv2.imshow("Detected lines", lines_img)
cv2.waitKey(0)        
cv2.destroyAllWindows()



 