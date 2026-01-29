import cv2

img = cv2.imread('C:/Users/migue/Downloads/figuras2.jpg')
gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
_,imgB = cv2.threshold(gray,40,255,cv2.THRESH_BINARY)

contornos,_ = cv2.findContours(imgB,cv2.RETR_EXTERNAL,cv2.CHAIN_APPROX_SIMPLE)
cv2.drawContours(img, contornos,-1,(25,0,255),2)

for c in contornos:
    area = cv2.contourArea(c)

    if area > 1000 and area < 1000:
        cv2.drawContours(img,c,0,(0,255,255),2)

cv2.imshow('Imagen de Entrada',img)
cv2.imshow('Imagen binarizada',imgB)
cv2.waitKey(0)
cv2.destroyAllWindows()
