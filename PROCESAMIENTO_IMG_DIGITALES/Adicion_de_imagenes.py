# para poder realizar la adicion y sustraccion de las imagenes deben de tener las mismas dimensiones y deben ser del mismo tipo, debe tener los mismos numeros de canales, RGB, binaria o escala de grises
import cv2
import numpy as np

img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

adicion=cv2.add(img1,img2)

cv2.imshow('Adicion de imagenes', adicion)

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_imagen1.txt', 'w') as f:
    for fila in img1:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Downloads/matriz_imagen2.txt', 'w') as f:
    for fila in img2:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Downloads/matriz_imagen_adicion.txt', 'w') as f:
    for fila in adicion:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

print("La matriz de las imagenes se ha guardado")

cv2.waitKey(0)
cv2.destroyAllWindows()
