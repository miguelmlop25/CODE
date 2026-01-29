import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

multiplicacion=cv2.multiply(img1,img2)
multiplicacion2 = img1*img2

cv2.imshow('Multiplicacion de imagenes', multiplicacion)
cv2.imshow('Multiplicacion simple de imagenes', multiplicacion2)

print('Imagen 1:')
print(img1[200,200])
print('Imagen 2:')
print(img2[200,200])

print('Usando las funciones de Opencv, multiplicacion: ', multiplicacion[200,200])
print('Usando la multiplicación convencional', multiplicacion2[200,200])

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_multiplicacion.txt', 'w') as f:
    for fila in multiplicacion:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Downloads/matriz_multiplicacion_simple.txt', 'w') as f:
    for fila in multiplicacion2:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

cv2.waitKey(0)
cv2.destroyAllWindows()