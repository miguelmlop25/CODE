import cv2
img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

adicion = cv2.add(img1,img2)
adicion2 = img1+img2

cv2.imshow('Adicion de imagenes',adicion)
cv2.imshow('Adicion simple de imagenes',adicion2)

print('Imagen 1:')
print(img1[200,200])
print('Imagen 2:')
print(img2[200,200])

print('Usando las funciones de Opencv, adicion: ',adicion[200,200])
print('Usando la suma convencional: ',adicion2[200,200])

# Guardar la matriz de la imagen como un archivo .txt
with open('C:/Users/migue/Downloads/matriz_adicion.txt', 'w') as f:
    for fila in adicion:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

with open('C:/Users/migue/Downloads/matriz_adicion_simple.txt', 'w') as f:
    for fila in adicion2:
        fila_formateada = ' '.join(' '.join('{:3d}'.format(channel) for channel in pixel) for pixel in fila)
        f.write(fila_formateada + '\n')

cv2.waitKey(0)
cv2.destroyAllWindows()