################################################################################################
# GUARDAR MATRIZ DE UNA IMAGEN BINARIA
import cv2
import numpy as np

# Cargar la imagen
img = cv2.imread('C:/Users/migue/Downloads/imagenbinaria.png', cv2.IMREAD_GRAYSCALE)

# Mostrar la imagen
cv2.imshow("Imagen binaria", img)
cv2.waitKey(2000)

# Convertir valores de píxeles a 0 y 1
img_binaria = img.copy()
img_binaria[img_binaria > 0] = 1

# Obtener dimensiones de la imagen
ancho = img.shape[1]
alto = img.shape[0]

print(str(ancho) + "x" + str(alto))

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_imagenbinaria.txt', 'w') as f:
    for fila in img_binaria:
        fila_formateada = ' '.join('{:1d}'.format(num) for num in fila)
        f.write(fila_formateada + '\n')

print("La matriz de la imagen se ha guardado en 'C:/Users/migue/Downloads/matriz_imagenbinaria.txt'.")
################################################################################################


################################################################################################
# GUARDAR MATRIZ DE UNA IMAGEN EN ESCALA DE GRISES
import cv2
import numpy as np

# Cargar la imagen
img = cv2.imread('C:/Users/migue/Downloads/escaladegrises.png', cv2.IMREAD_GRAYSCALE)

# Mostrar la imagen
cv2.imshow("Imagen en escala de grises", img)
cv2.waitKey(2000)

# Obtener dimensiones de la imagen
ancho = img.shape[1]
alto = img.shape[0]

print(str(ancho) + "x" + str(alto))

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_escaladegrises.txt', 'w') as f:
    for fila in img:
        fila_formateada = ' '.join('{:3d}'.format(num) for num in fila)
        f.write(fila_formateada + '\n')

print("La matriz de la imagen se ha guardado en 'C:/Users/migue/Downloads/matriz_escaladegrises.txt'.")
################################################################################################


################################################################################################
# GUARDAR MATRIZ DE UNA IMAGEN A COLOR
import cv2
import numpy as np

# Cargar la imagen a color
img = cv2.imread('C:/Users/migue/Downloads/imagencolor.png')

# Mostrar la imagen
cv2.imshow("Imagen a color", img)
cv2.waitKey(2000)

# Obtener dimensiones de la imagen
ancho = img.shape[1]
alto = img.shape[0]

print(str(ancho) + "x" + str(alto))

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_imagencolor.txt', 'w') as f:
    for fila in img:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

print("La matriz de la imagen se ha guardado en 'C:/Users/migue/Downloads/matriz_imagencolor.txt'.")
################################################################################################

