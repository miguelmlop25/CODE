import cv2
import numpy as np
from matplotlib import pyplot as plt

img=cv2.imread('C:/Users/migue/Downloads/EG.jpg')
img_rgb=cv2.cvtColor(img,cv2.COLOR_BGR2RGB)
img_gray=cv2.cvtColor(img,cv2.COLOR_BGR2GRAY)

#cv2.imshow("Imagen original",img)
#cv2.imshow("Escanor gray", img_gray)

#Cálculo del Histograma
hist=cv2.calcHist([img_gray], [0], None, [256], [0,256])

#Graficación del Histograma
plt.figure(figsize=(12.8,4.8))

plt.subplot(121)
plt.imshow(img_gray, 'gray')
plt.subplot(122)
plt.grid("on")
plt.plot(hist)
           
plt.show()
