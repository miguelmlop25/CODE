# Mostrar la matriz y el tamaño de una imagen binaria
from PIL import Image
import numpy as np
filepath="C:/Users/migue/Downloads/imagenbinaria.jpg"
img=Image.open(filepath)
print(img)
img.show()
width=img.width
heiht=img.height
print("La altura de la imagen es: ", heiht)
print("El ancho de la imagen es: ", width)
matrix=np.asarray(img)
print("La matriz de la imagen es: ", matrix)
print("========================================================")


# Mostrar la matriz y el tamaño de una imagen en escala de grises
from PIL import Image
import numpy as np
filepath="C:/Users/migue/Downloads/escaladegrises.jpg"
img=Image.open(filepath)
print(img)
img.show()
width=img.width
heiht=img.height
print("La altura de la imagen es: ", heiht)
print("El ancho de la imagen es: ", width)
matrix=np.asarray(img)
print("La matriz de la imagen es: ", matrix)
print("========================================================")


# Mostrar la matriz y el tamaño de una imagen a color
from PIL import Image
import numpy as np
filepath="C:/Users/migue/Downloads/imagencolor.jpg"
img=Image.open(filepath)
print(img)
img.show()
width=img.width
heiht=img.height
print("La altura de la imagen es: ", heiht)
print("El ancho de la imagen es: ", width)
matrix=np.asarray(img)
print("La matriz de la imagen es: ", matrix)
print("========================================================")


