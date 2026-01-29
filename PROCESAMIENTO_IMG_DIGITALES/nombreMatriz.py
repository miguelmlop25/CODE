import cv2
import numpy as np
import os

# Lee la imagen
img = cv2.imread('C:/Users/migue/Downloads/flor.jpg')

# Muestra la imagen
cv2.imshow("Imagen a color", img)
cv2.waitKey(2000)

# Obtiene las dimensiones de la imagen
wid = img.shape[1]
hgt = img.shape[0]
print(str(wid)+"x"+str(hgt))

# Carpeta de descargas del usuario
download_folder = os.path.expanduser("~") + "/Downloads"

# Guarda la matriz de la imagen en un archivo de texto en la carpeta de descargas
file_path = os.path.join(download_folder, 'matriz_imagen.txt')
with open(file_path, 'w') as f:
    for row in img:
        np.savetxt(f, row)

print("La matriz de la imagen se ha guardado en:", file_path)
