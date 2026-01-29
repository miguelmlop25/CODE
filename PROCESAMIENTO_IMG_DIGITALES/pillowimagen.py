# Mostrar la matriz y el tamaño de una imagen usando la librería Pillow
from PIL import Image
import numpy as np

filepath="C:/Users/migue/Downloads/imagen.jpg"

img=Image.open(filepath)
print(img)
img.show()

width=img.width
heiht=img.height

print("La altura de la imagen es: ", heiht)
print("El ancho de la imagen es: ", width)

matrix=np.asarray(img)
print("La matriz de la imagen es: ", matrix)


# libreria pillow