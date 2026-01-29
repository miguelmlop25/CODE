import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

resta=cv2.subtract(img1,img2)
resta2 = img1-img2

cv2.imshow('Resta de imagenes', resta)
cv2.imshow('Resta simple de imagenes', resta2)

print('Imagen 1:')
print(img1[200,200])
print('Imagen 2:')
print(img2[200,200])

print('Usando las funciones de Opencv, resta: ', resta[200,200])
print('Usando la resta convencional', resta2[200,200])

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_resta.txt', 'w') as f:
    for fila in resta:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Downloads/matriz_resta_simple.txt', 'w') as f:
    for fila in resta2:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

cv2.waitKey(0)
cv2.destroyAllWindows()






