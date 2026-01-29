# ROTACION MODIFICADA
import cv2
import numpy as np

img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')

filas, columna, n=img1.shape

M=cv2.getRotationMatrix2D((columna//2,filas//2),120,.5)

img_n= cv2.warpAffine(img1,M,(columna,filas))

cv2.imshow("imagen1",img1)
cv2.imshow("rotacion",img_n)

cv2.waitKey(0)
cv2.destroyAllWindows()