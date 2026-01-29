import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

div=cv2.divide(img1,img2)
div2 = img1/img2

cv2.imshow('Division de imagenes', div)
cv2.imshow('Division simple de imagenes', div2)

print('Imagen 1:')
print(img1[200,200])
print('Imagen 2:')
print(img2[200,200])

print('Usando las funciones de Opencv, division: ', div[200,200])
print('Usando la division convencional', div2[200,200])

cv2.waitKey(0)
cv2.destroyAllWindows()

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_division.txt', 'w') as f:
    for fila in div:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Downloads/matriz_division_simple.txt', 'w') as f:
    for fila in div2:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

