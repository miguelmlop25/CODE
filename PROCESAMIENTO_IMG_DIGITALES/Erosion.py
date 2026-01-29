# FILTROS

# OPERACIONES MORFOLOGICAS

#El kernel que se está utilizando es una máscara de 3x3
# describir la diferencia entre la original y la erosionada, diferencia de las matrices
# Erosion disminuye su grosor, resta elimina
# dilatacion aumenta su grosor, es para rellenar no para eliminar, es para unir, incrementa

import cv2

img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
imgG = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
_,imgB = cv2.threshold(imgG, 120, 255, cv2.THRESH_BINARY)

# morfología recta
elemento_e = cv2.getStructuringElement(cv2.MORPH_RECT,(3,3))

erosion = cv2.erode(imgB, elemento_e)

cv2.imshow('Imagen Erosionada', erosion)
cv2.imshow('Imagen Original', imgB)

print(elemento_e)

print(erosion)

cv2.waitKey(0)
cv2.destroyAllWindows()
