# GUARDAR MATRIZ DE UNA IMAGEN A COLOR
import cv2
import numpy as np

# Cargar la imagen a color
img = cv2.imread('C:/Users/migue/Documents/imagen_rotada_45.jpg')
img = cv2.imread('C:/Users/migue/Documents/imagen_rotada_90.jpg')
img = cv2.imread('C:/Users/migue/Documents/imagen_rotada_270.jpg')
img = cv2.imread('C:/Users/migue/Documents/imagen_rotada_180.jpg')
img = cv2.imread('C:/Users/migue/Documents/imagen_original.jpg')

# Mostrar la imagen
cv2.imshow("Imagen", img)
cv2.waitKey(2000)


# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Documents/matriz_imagen_rotada_45.txt', 'w') as f:
    for fila in img:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_rotada_90.txt', 'w') as f:
    for fila in img:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_rotada_270.txt', 'w') as f:
    for fila in img:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_rotada_180.txt', 'w') as f:
    for fila in img:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_original.txt', 'w') as f:
    for fila in img:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')        

print("La matriz de las imágenes se han guardado en 'C:/Users/migue/Documents/'.")




