# Filtros que maneja la vecindad

# Filtro pasa alta, permite realzar
# vecindad 8
import cv2
import numpy as np
img = cv2.imread('C:/Users/migue/Downloads/a.png')

k1 = np.array([[0,-1,0],[-1,5,-1],[0,-1,0]])
k2 = np.array([[-1,-1,-1],[-1,9,-1],[-1,-1,-1]])
k3 = np.array([[1,-2,1],[-2,5,-2],[1,-2,1]])

k1 = k1/(np.sum(k1))
k2 = k2/(np.sum(k2))
k3 = k3/(np.sum(k3))

img_pa1 = cv2.filter2D(img, -1, k1)
img_pa2 = cv2.filter2D(img, -1, k2)
img_pa3 = cv2.filter2D(img, -1, k3)

cv2.imshow('Imagen original', img)
cv2.imshow('img_pb1', img_pa1)
cv2.imshow('img_pb2', img_pa2)
cv2.imshow('img_pb3', img_pa3)

cv2.waitKey(0)
cv2.destroyAllWindows()


