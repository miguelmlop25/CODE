# TRASPONER IMAGEN MODIFICADO
import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

img2=cv2.resize(img2,(320,240),cv2.INTER_AREA)

cv2.imshow('imagen 1', img1)
cv2.imshow('imagen 2', img2)

img1_r = img1[30:270,50:370]

img_n1 = cv2.addWeighted(img1_r, 0.5, img2, 0.7,0)

img1[30:270,50:370]=img_n1

cv2.imshow('imagen final', img1)

cv2.waitKey(0)
cv2.destroyAllWindows()