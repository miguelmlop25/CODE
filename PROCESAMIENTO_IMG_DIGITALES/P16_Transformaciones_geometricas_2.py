# REDIMENSIONALIZACION Y FACTOR ESCALA
import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')

filas, columna, n=img1.shape
f_Escala= 623/filas

columnas_n=int(columna*f_Escala)
filas_n=int(filas*f_Escala)

red=cv2.resize(img1,(columnas_n,filas_n),cv2.INTER_AREA)

print("dimensiones de la imagen original:",img1.shape)
print("dimensiones de la imagen redimensionada:",red.shape)
print("factor escala:",f_Escala)

cv2.imshow("imagen1",img1)
cv2.imshow("redimensionalizacion",red)

print(red.shape)

cv2.waitKey(0)
cv2.destroyAllWindows()