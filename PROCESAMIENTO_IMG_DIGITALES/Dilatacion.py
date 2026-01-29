## erosion, disminuye sus grosor, 
# dilatacion aumenta su grosor
# apertura, aplica erosion y luego dilatacion
# cierre, aplica dilatacion, lurgo orsion

import cv2

img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
imgG = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
_,imgB = cv2.threshold(imgG, 120, 255, cv2.THRESH_BINARY)

# morfología recta
elemento_e = cv2.getStructuringElement(cv2.MORPH_RECT,(3,3))

dilatacion = cv2.dilate(imgB, elemento_e)

cv2.imshow('Imagen Dilatada', dilatacion)
cv2.imshow('Imagen Original', imgB)

cv2.waitKey(0)
cv2.destroyAllWindows()

