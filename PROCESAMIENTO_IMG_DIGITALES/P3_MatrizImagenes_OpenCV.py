# Mostrar matriz de una imagen binaria
import cv2
import numpy as np
img=cv2.imread('C:/Users/migue/Downloads/imagenbinaria.jpg')
cv2.imshow("Imagen binaria", img)
cv2.waitKey(2000)
wid=img.shape[1]
hgt=img.shape[0]
print(str(wid)+"x"+str(hgt))
print("La matriz de la imagen es: ", img)
print("========================================================")


# Mostrar matriz de una imagen en escala de grises
import cv2
import numpy as np
img=cv2.imread('C:/Users/migue/Downloads/escaladegrises.jpg')
cv2.imshow("Imagen en escala de grises", img)
cv2.waitKey(2000)
wid=img.shape[1]
hgt=img.shape[0]
print(str(wid)+"x"+str(hgt))
print("La matriz de la imagen es: ", img)
print("========================================================")


# Mostrar matriz de una imagen a color
import cv2
import numpy as np
img=cv2.imread('C:/Users/migue/Downloads/imagencolor.jpg')
cv2.imshow("Imagen a color", img)
cv2.waitKey(2000)
wid=img.shape[1]
hgt=img.shape[0]
print(str(wid)+"x"+str(hgt))
print("La matriz de la imagen es: ", img)
print("========================================================")

