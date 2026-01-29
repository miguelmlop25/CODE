import cv2
import numpy as np

img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')

hsvimg = cv2.cvtColor(img,cv2.COLOR_BGR2HSV)

cv2.imshow('Imagen BGR',img)
cv2.imshow('Imagen HSV',hsvimg)

h, s, v = cv2.split(hsvimg)

print(np.amax(h))
print(np.amax(s))
print(np.amax(v))

cv2.waitKey(0)
cv2.destroyAllWindows()