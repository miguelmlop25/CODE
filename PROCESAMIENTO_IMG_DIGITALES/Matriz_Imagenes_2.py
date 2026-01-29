import cv2
import os
import numpy as np 

# Cargar la imagen especificando la ruta donde se encuentra 
img = cv2.imread('C:/Users/migue/Downloads/imagen.jpg')
wid = img.shape[1]
hig = img.shape[0]

# Definir las matrices de rotación para cada ángulo (90, 270, 45 y 180 grados)
rotation_1 = cv2.getRotationMatrix2D((wid/2, hig/2), 90, 0.5)
rotation_2 = cv2.getRotationMatrix2D((wid/2, hig/2), 270, 0.5)
rotation_3 = cv2.getRotationMatrix2D((wid/2, hig/2), 45, 0.5)
rotation_4 = cv2.getRotationMatrix2D((wid/2, hig/2), 180, 0.5)

# Aplicar las transformaciones de rotación a la imagen
img_rot_1 = cv2.warpAffine(img, rotation_1, (wid, hig))
img_rot_2 = cv2.warpAffine(img, rotation_2, (wid, hig))
img_rot_3 = cv2.warpAffine(img, rotation_3, (wid, hig))
img_rot_4 = cv2.warpAffine(img, rotation_4, (wid, hig))

# Ruta para guardar las imágenes rotadas
ruta_guardado = 'C:/Users/migue/Documents/'

# Guardar las imágenes rotadas en la ruta especificada
cv2.imwrite(os.path.join(ruta_guardado, 'imagen_rotada_90.jpg'), img_rot_1)
cv2.imwrite(os.path.join(ruta_guardado, 'imagen_rotada_270.jpg'), img_rot_2)
cv2.imwrite(os.path.join(ruta_guardado, 'imagen_rotada_45.jpg'), img_rot_3)
cv2.imwrite(os.path.join(ruta_guardado, 'imagen_rotada_180.jpg'), img_rot_4)

# Mostrar la imagen original y las imágenes rotadas
cv2.imshow('Orientacion original', img)
cv2.imshow('Rotacion a 90 grados', img_rot_1)
cv2.imshow('Rotacion a 270 grados', img_rot_2)
cv2.imshow('Rotacion a 45 grados', img_rot_3)
cv2.imshow('Rotacion a 180 grados', img_rot_4)

cv2.waitKey()
