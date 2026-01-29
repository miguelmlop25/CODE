import cv2
import numpy as np

# Cargar la imagen de entrada
img = cv2.imread('C:/Users/migue/Downloads/carro.jpg', cv2.IMREAD_COLOR)
gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)

# Deteccionde circulos
circles = cv2.HoughCircles(gray, cv2.HOUGH_GRADIENT, dp=1, minDist=50,
                           param1=100, param2=30, minRadius=10, maxRadius=50)

if circles is not None:
    circles = np.round(circles[0,:]).astype("int")
    for (x, y, r) in circles:
        cv2.circle(gray, (x, y), r, (0, 255, 0), 2)
        cv2.circle(gray, (x, y), 2, (0, 0, 255), 3)

# Deteccion de lineas
edges = cv2.Canny(gray, 50, 150, apertureSize=3)
lines = cv2.HoughLines(edges, rho=1, theta=np.pi/180, threshold=120)

if lines is not None:
    for line in lines:
        rho, theta=line[0]
        a = np.cos(theta)
        b = np.sin(theta)
        x0 = a * rho
        y0 = b * rho
        x1 = int(x0 + 1000 * (-b))
        y1 = int(y0 + 1000 * (a))
        x2 = int(x0 - 1000 * (-b))
        y2 = int(y0 - 1000 * (a)) 
        cv2.line(gray, (x1,y1), (x2,y2), (0,255,0),2)

# Mostrar la imagen con los circulos y lineas detectadas 
cv2.imshow('Circulos y Lineas Detectados', gray)
cv2.imshow('Original', img)
cv2.waitKey(0)
cv2.destroyAllWindows()           
        


