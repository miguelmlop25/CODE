import cv2
import numpy as np 

# Cargar la imagen especificando la ruta donde se encuentra 
img=cv2.imread('C:/Users/migue/Downloads/imagen.jpg')

# Redimensionar la imagen original a diferentes tamaños
img_original = cv2.resize(img, (0, 0), fx=1, fy=1)  # Tamaño original
img_mitad = cv2.resize(img, (0, 0), fx=0.50, fy=0.50)  # Reducir a la mitad
img_doble = cv2.resize(img, (0, 0), fx=2, fy=2)  # Duplicar el tamaño
img_30 = cv2.resize(img, (0, 0), fx=0.30, fy=0.30)  # Reducir al 30%
img_70 = cv2.resize(img, (0, 0), fx=0.70, fy=0.70)  # Reducir al 70%

# Mostrar la imagen original y las imágenes redimensionadas
cv2.imshow('Imagen con el tamaño original', img_original)
cv2.imshow('Imagen reducida a la mitad', img_mitad)
cv2.imshow('Imagen con el tamaño duplicado', img_doble)
cv2.imshow('Imagen reducida al 30 por ciento de las dimensiones originales', img_30)
cv2.imshow('Imagen reducida al 70 por ciento de las dimensiones originales', img_70)

cv2.waitKey()
