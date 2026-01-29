import cv2
import numpy as np

img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
imgG = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg', 0)

fil, col = imgG.shape

O_identidad = np.zeros((fil,col), dtype=np.uint8)

for j in range(0, fil):
    for i in range (0, col):
        O_identidad[j,i] = imgG[j,i]

cv2.imshow('IMAGEN ORIGINAL', img)
cv2.imshow('IMAGEN EN ESCALA DE GRISES', imgG)
cv2.imshow('OPERADOR IDENTIDAD', O_identidad) 

cv2.waitKey(0)
