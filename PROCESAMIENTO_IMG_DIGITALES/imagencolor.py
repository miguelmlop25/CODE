
import cv2
import numpy as np
img=cv2.imread('C:/Users/migue/Downloads/flor.jpg')
cv2.imshow("Imagen a color", img)
cv2.waitKey(2000)
wid=img.shape[1]
hgt=img.shape[0]
print(str(wid)+"x"+str(hgt))
print("La matriz de la imagen es: ", img)

