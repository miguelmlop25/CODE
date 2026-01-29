# filtro apara suavizar, eliminar el ruido
import cv2
img=cv2.imread('C:/Users/migue/Downloads/a.png')

fg = cv2.GaussianBlur(img, (3,3), 1)

cv2.imshow('Imagen original', img)
cv2.imshow('Imagen filtrada', fg)

cv2.waitKey(0)
cv2.destroyAllWindows()
