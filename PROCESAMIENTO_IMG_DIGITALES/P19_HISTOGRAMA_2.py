import cv2
import numpy as np
from matplotlib import pyplot as plt

img=cv2.imread('C:/Users/migue/Downloads/chica.jpg')
img_rgb=cv2.cvtColor(img,cv2.COLOR_BGR2RGB)
color=('r','g','b')

cv2.imshow("Imagen original",img)

#Calculo del Histograma

for i, c in enumerate(color):

    histo=cv2.calcHist([img_rgb], [i], None, [256], [0,256])
    #Graficacion del Histograma
    plt.plot(histo, color=c)
    plt.xlim([0,256])
    plt.show()