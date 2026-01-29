# TRASLACION MODIFICADA
import cv2
import numpy as np

img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
filas, columna, n=img1.shape

M=np.float32([[1,0,-90],[0,1,200]])

img_n= cv2.warpAffine(img1,M,(columna,filas))

cv2.imshow("imagen1",img1)
cv2.imshow("traslacion",img_n)

print(img_n.shape)

cv2.waitKey(0)
cv2.destroyAllWindows()