import cv2

img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
imgG = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg', 0)

cv2.imshow('IMAGEN ORIGINAL', img)
cv2.imshow('IMAGEN EN ESCALA DE GRISES', imgG)

cv2.waitKey(0)
cv2.destroyAllWindows()