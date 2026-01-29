import cv2
import numpy as np
img = cv2.imread('C:/Users/migue/Downloads/a.png')

fm = cv2.medianBlur(img, 5)

cv2.imshow('Imagen original', img)
cv2.imshow('Imagen aplicada el filtro de la Mediana', fm)

cv2.waitKey(0)
cv2.destroyAllWindows()


