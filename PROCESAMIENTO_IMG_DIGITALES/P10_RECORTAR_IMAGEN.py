import cv2
import numpy as np

# Cargar la imagen
img = cv2.imread('C:/Users/migue/Downloads/imagen.jpg')

# Obtener dimensiones de la imagen
wid = img.shape[1]
hgt = img.shape[0]

print(str(wid) + "x" + str(hgt))

# Recorte superior
img_sup = img[0:200, :]

# Recorte inferior
img_inf = img[hgt-200:hgt, :]

# Recorte derecho
img_der = img[:, wid-200:wid]

# Recorte izquierdo
img_izq = img[:, 0:200]

# Recorte central
centro_x = wid // 2
centro_y = hgt // 2
img_centro = img[centro_y - 100:centro_y + 100, centro_x - 100:centro_x + 100]

# Obtener dimensiones de los recortes
wid_sup = img_sup.shape[1]
hgt_sup = img_sup.shape[0]

wid_inf = img_inf.shape[1]
hgt_inf = img_inf.shape[0]

wid_der = img_der.shape[1]
hgt_der = img_der.shape[0]

wid_izq = img_izq.shape[1]
hgt_izq = img_izq.shape[0]

wid_centro = img_centro.shape[1]
hgt_centro = img_centro.shape[0]

print("Recorte Superior:", str(wid_sup) + "x" + str(hgt_sup))
print("Recorte Inferior:", str(wid_inf) + "x" + str(hgt_inf))
print("Recorte Derecho:", str(wid_der) + "x" + str(hgt_der))
print("Recorte Izquierdo:", str(wid_izq) + "x" + str(hgt_izq))
print("Recorte Centro:", str(wid_centro) + "x" + str(hgt_centro))

# Mostrar imágenes
cv2.imshow('Imagen Original', img)
cv2.imshow('Recorte Superior', img_sup)
cv2.imshow('Recorte Inferior', img_inf)
cv2.imshow('Recorte Derecho', img_der)
cv2.imshow('Recorte Izquierdo', img_izq)
cv2.imshow('Recorte Central', img_centro)

cv2.waitKey()
