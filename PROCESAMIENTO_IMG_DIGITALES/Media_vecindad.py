# Se suman aquellos pixeles que tiene a su alrededor, vecindad de 8
import cv2
import numpy as np
img = cv2.imread('C:/Users/migue/Downloads/a.png')

k = np.array([[1,1,1],[1,1,1],[1,1,1]])

k = k/9

fm = cv2.filter2D(img, -1, k)

cv2.imshow('Imagen original', img)
cv2.imshow('Imagen filtrada', fm)

cv2.waitKey(0)
cv2.destroyAllWindows()




