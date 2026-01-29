import cv2
import numpy as np

# Cargar todas las imagenes 
img45 = cv2.imread('C:/Users/migue/Documents/imagen_rotada_45.jpg')
img90 = cv2.imread('C:/Users/migue/Documents/imagen_rotada_90.jpg')
img270 = cv2.imread('C:/Users/migue/Documents/imagen_rotada_270.jpg')
img180 = cv2.imread('C:/Users/migue/Documents/imagen_rotada_180.jpg')
img_original = cv2.imread('C:/Users/migue/Documents/imagen_original.jpg')

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Documents/matriz_imagen_rotada_45.txt', 'w') as f:
    for fila in img45:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_rotada_90.txt', 'w') as f:
    for fila in img90:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_rotada_270.txt', 'w') as f:
    for fila in img270:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_rotada_180.txt', 'w') as f:
    for fila in img180:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Documents/matriz_imagen_original.txt', 'w') as f:
    for fila in img_original:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')        

print("La matriz de las imágenes se han guardado en 'C:/Users/migue/Documents/'.")

# Mostrar las imagenes
cv2.imshow("Imagen rotada a 45 grados", img45)
cv2.imshow("Imagen rotada a 90 grados", img90)
cv2.imshow("Imagen rotada a 270 grados", img270)
cv2.imshow("Imagen rotada a 180 grados", img180)
cv2.imshow("Imagen original", img_original)

cv2.waitKey(2000)



