import cv2
import numpy as np

imgG = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg',0 )

fil,col = imgG.shape
imgB = np.zeros((fil+2,col+2),dtype = np.uint8)

umbral = 120

for j in range(1,fil+1):                
    for i in range (1,col+1):
        if (imgG[j-1,i-1]<umbral):
            imgB [j,i] = 0
        else:
            imgB [j,i] = 255
            
imgF0=np.array(imgB[1:fil+1, 1:col+1],dtype = np.uint8)

element_d = cv2.getStructuringElement(cv2.MORPH_RECT,(3, 3))
dilatacion = cv2.dilate(imgF0,element_d)

imgF = np.zeros((fil+2,col+2),dtype = np.uint8)

for j in range(1,fil+1):                
    for i in range (1,col+1):
        if (imgB[j,i] ==255):
            imgF[j-1,i-1] =255
            imgF[j-1,i] =255
            imgF[j-1,i+1] =255
            imgF[j,i-1] =255
            imgF[j,i] =255
            imgF[j,i+1] =255
            imgF[j+1,i-1] =255
            imgF[j+1,i] =255
            imgF[j+1,i+1] =255
                   
imgF1=np.array(imgF[1:fil+1, 1:col+1],dtype = np.uint8)

cv2.imshow("Imagen Dilatada usando la FUNCION DE OPENCV",dilatacion);
cv2.imshow("Imagen Binaria",imgB);
cv2.imshow("Imagen Dilatada de forma manual",imgF1);

cv2.waitKey(0)                                                 
cv2.destroyAllWindows()
