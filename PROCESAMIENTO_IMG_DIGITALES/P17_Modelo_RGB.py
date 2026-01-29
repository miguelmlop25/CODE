# MODELO RGB
# El modelo RGB, está basado en la llamada "sintesis aditiva", donde las intensidades de luz
# relativas al rojo, verde y azul son sumados entre sí, para conseguir 
# distintos colores, incluyendo el negro  el blanco

# Las imágenes con el modelo RGB contienen tres panos de imágenes 
# independientes, uno para cada color primario 

# EL MODELO HSV - PARTE TEÓRICA

# Las siglas H,S y V corresponden a Tono (Hue), Saturación (Saturacion) y
# Valor (Value) respectivamente. También se denomina HSB siendo B el brillo (brighness),
# define un modelo de color en términos de sus componentes costituyentes 
# en coordenadas cilíndricas

# Uso

# Es común que deseemos elegir un color adecuado para algunas de nuestras aplicaciones, cuando es así 
# resulta muy útil usar la ruleta HSV. En ella la matriz se representa por una región circular; 
# una región triangular separada, puede ser usada para presentar la saturación y el valor del color

import cv2
img_1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img_2 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img_3 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')

b, g, r = cv2.split(img_1)
b, g, r = cv2.split(img_2)
b, g, r = cv2.split(img_3)

img_1[:,:,2] = 0
img_1[:,:,1] = 0

img_2[:,:,2] = 0
img_2[:,:,1] = 255

img_3[:,:,2] = 255
img_3[:,:,1] = 0

cv2.imshow('Azul', img_1)
cv2.imshow('Verde', img_2)
cv2.imshow('Rojo', img_3)


cv2.waitKey(0)
cv2.destroyAllWindows()