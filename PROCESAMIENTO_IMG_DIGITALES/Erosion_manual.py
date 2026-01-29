import cv2
import numpy as np

img = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
imgG = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)

umbral = 120

fil,col = imgG.shape
imgB = np.zeros((fil+2, col+2), dtype=np.uint8)

for j in range (1, fil+1):
    for i in range (1, col+1):
        if (imgG[j-1, i-1]>=120):
            imgB [j, i] = 255
        else: 
            imgB[j,i]=0
element_e=cv2.getStructuringElement(cv2.MORPH_RECT,(3,3))
erosion=cv2.erode(imgB, element_e)

imgF1 = np.zeros((fil, col), dtype=np.uint8)

for j in range(1, fil+1):
    for i in range (1, col+1):
        if (imgB[j,i]==255):
            if (imgB[j-1,i-1] == 0 or
                imgB[j-1,i]==0
                or imgB[j-1,i+1]==0
                or imgB[j,i-1]==0
                or imgB[j,i+1]==0
                or imgB[j+1,i-1]==0
                or imgB[j+1,i]==0
                or imgB[j+1,i+1]==0):
                imgF1[j-1,i-1]=0
            else:
                imgF1[j-1,i-1]=255

cv2.imshow("Imagen Erosionada usando la FUNCION DE OPENCV", erosion);
cv2.imshow("Imagen EROSIONADA MANUALMENTE", imgF1);
cv2.imshow("Imagen Binaria", imgB);

cv2.waitKey(0)
cv2.destroyAllWindows()

            
