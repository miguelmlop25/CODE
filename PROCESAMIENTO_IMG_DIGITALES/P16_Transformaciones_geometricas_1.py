# REDIMENSIONALIZACION
import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')

red= cv2.resize(img1,(960,540),cv2.INTER_AREA)

cv2.imshow("Imagen",img1)
cv2.imshow("redimensionalizacion",red)

print(red.shape)

cv2.waitKey(0)
cv2.destroyAllWindows()