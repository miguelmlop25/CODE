import cv2
import numpy as np 

# Cargar la imagen especificando la ruta donde se encuentra 
img=cv2.imread('C:/Users/migue/Downloads/imagen.jpg')

# Redimensionar la imagen a diferentes tamaños
img_original = cv2.resize(img, (400, 400), interpolation=cv2.INTER_CUBIC)  # Tamaño original (400x400px)
img_mitad = cv2.resize(img, (200, 200), interpolation=cv2.INTER_CUBIC)  # Reducir a la mitad (200x200px)
img_doble = cv2.resize(img, (800, 800), interpolation=cv2.INTER_CUBIC)  # Duplicar el tamaño (800x800px)
img_300 = cv2.resize(img, (300, 300), interpolation=cv2.INTER_CUBIC)  # Redimensionar a 300x300px

# Mostrar la imagen original y las imágenes redimensionadas
cv2.imshow('Tamaño original de la imagen: 400x400px', img_original)
cv2.imshow('Tamaño de la imagen: 200x200px ', img_mitad)
cv2.imshow('Tamaño de la imagen: 800x800px', img_doble)
cv2.imshow('Tamaño de la imagen: 300x300px', img_300)

cv2.waitKey()
