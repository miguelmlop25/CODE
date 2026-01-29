import cv2 

img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

adicion2 = img1+img2

cv2.imshow('Adicion simple de imagenes', adicion2)

cv2.waitKey(0)
cv2.destroyAllWindows()