# RECORTAR IMAGEN
import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

img2=cv2.resize(img2,(320,240),cv2.INTER_AREA)

cv2.imshow('imagen 1', img1)
cv2.imshow('imagen 2', img2)

img1_r = img1[0:240,0:320]

cv2.imshow('parte recortada de imagen 1', img1_r)

print(img1.shape)
print(img2.shape)

cv2.waitKey(0)
cv2.destroyAllWindows()