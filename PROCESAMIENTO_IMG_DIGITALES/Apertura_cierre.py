#closed, morfologia cerrada
# open, morfologia abierta

import cv2

img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
imgG = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
_,imgB = cv2.threshold(imgG, 120, 255, cv2.THRESH_BINARY)

kernel = cv2.getStructuringElement(cv2.MORPH_RECT,(3,3))

cierre = cv2.morphologyEx(imgB, cv2.MORPH_CLOSE, kernel)
apertura = cv2.morphologyEx(imgB, cv2.MORPH_OPEN, kernel)

cv2.imshow('Imagen Original', imgB)
cv2.imshow('Operador Cierre', cierre)
cv2.imshow('Operador Apertura', apertura)

cv2.waitKey(0)
cv2.destroyAllWindows()






# estructura

#kernel = cv2.getStructuringElement(cv2.MORPH_RECT, (5, 5))
#closed = cv2.morphologyEx(imgB, cv2.MORPH_CLOSE, kernel)
#opened = cv2.morphologyEx(imgB, cv2.MORPH_OPEN, kernel)