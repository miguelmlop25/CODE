import cv2
img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')

hsvimg = cv2.cvtColor(img,cv2.COLOR_BGR2HSV)
imghsv = cv2.cvtColor(hsvimg,cv2.COLOR_HSV2BGR)

cv2.imshow('Imagen BGR', img)
cv2.imshow('Imagen HSV', hsvimg)
cv2.imshow('Imagen HSV - RGB', imghsv)

cv2.waitKey(0)
cv2.destroyAllWindows()
