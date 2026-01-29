import cv2

img = cv2.imread('C:/Users/migue/Downloads/figuras.jpg')
gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
_,B = cv2.threshold(gray,40,255,cv2.THRESH_BINARY)

contornos1,_ = cv2.findContours(B,cv2.RETR_EXTERNAL,cv2.CHAIN_APPROX_NONE)
contornos2,_ = cv2.findContours(B,cv2.RETR_EXTERNAL,cv2.CHAIN_APPROX_SIMPLE)

cv2.drawContours(img, contornos2,0,(0,255,255),3)

print('len(contornos1[3]) = ',len(contornos1[3]))
print('len(contornos2[3]) = ',len(contornos2[3]))

cv2.imshow('Imagen', img)
cv2.imshow('Imagen Binarizada', B)

cv2.waitKey(0)
cv2.destroyAllWindows()

