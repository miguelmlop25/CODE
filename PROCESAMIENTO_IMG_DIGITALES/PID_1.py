import cv2
import numpy as np

img = cv2.imread('C:/Users/migue/Downloads/imagen.jpg')

imgG = cv2.imread('C:/Users/migue/Downloads/imagen.jpg', 0)

umbral = 150

umbral1 = 100  # los umbrales seleccionados son al azar.

umbra12 = 150

fil, col = img.shape[:2]

# Arrays para los operadores
O_Identidad = np.zeros((fil, col), dtype=np.uint8)
O_inverso_o_negativo = np.zeros((fil, col), dtype=np.uint8)
O_inverso_o_negativo_RGB = np.zeros((fil, col), dtype=np.uint8)
O_umbral = np.zeros((fil, col), dtype=np.uint8)
O_umbral_inv = np.zeros((fil, col), dtype=np.uint8)
O_intervalo_umbral = np.zeros((fil, col), dtype=np.uint8)
O_intervalo_umbral_inv = np.zeros((fil, col), dtype=np.uint8)
O_escala_gris = np.zeros((fil, col), dtype=np.uint8)
O_escala_gris_inv = np.zeros((fil, col), dtype=np.uint8)
O_extension = np.zeros((fil, col), dtype=np.uint8)

# Recorrido de la imagen BGR
azul, verde, rojo = cv2.split(img)

for j in range(fil):
    for i in range(col):
        # Operador de Identidad
        O_Identidad[j, i] = imgG[j, i]

        # Operador inverso negativo
        O_inverso_o_negativo[j, i] = 255 - imgG[j, i]

        # Canal azul
        azul[j, i] = 255 - azul[j, i]

        # Canal verde
        verde[j, i] = 255 - verde[j, i]

        # Canal rojo
        rojo[j, i] = 255 - rojo[j, i]

        # Gris
        O_inverso_o_negativo_RGB[j, i] = 255 - imgG[j, i]

        # Operador Umbral (Binarización)
        if imgG[j, i] <= umbral:
            O_umbral[j, i] = 0
        else:
            O_umbral[j, i] = 255

        # Operador Umbral (binarización negativa)
        if imgG[j, i] < umbral:
            O_umbral_inv[j, i] = 255
        else:
            O_umbral_inv[j, i] = 0

        # Operador intervalo de umbral binario
        if imgG[j, i] <= umbral1 or imgG[j, i] >= umbra12:
            O_intervalo_umbral[j, i] = 255
        else:
            O_intervalo_umbral[j, i] = 0

        # Operador intervalo de umbral binario invertido
        if imgG[j, i] <= umbral1 or imgG[j, i] >= umbra12:
            O_intervalo_umbral_inv[j, i] = 0
        else:
            O_intervalo_umbral_inv[j, i] = 255

        # Operador umbral de escala de grises
        if imgG[j, i] < umbral1 or imgG[j, i] >= umbra12:
            O_escala_gris[j, i] = 255
        else:
            O_escala_gris[j, i] = imgG[j, i]

        # Operador umbral de escala de grises invertido
        if imgG[j, i] < umbral1 or imgG[j, i] > umbra12:
            O_escala_gris_inv[j, i] = 255
        else:
            O_escala_gris_inv[j, i] = imgG[j, i]

        # Operador de Extensión
        if imgG[j, i] <= umbral1 or imgG[j, i] >= umbra12:
            O_extension[j, i] = 0
        else:
            O_extension[j, i] = ((imgG[j, i] - umbral1) * (255)) / (umbra12 - umbral1)

imgU = cv2.merge((azul, verde, rojo))

while True:
    cv2.imshow('IMAGEN ORIGINAL', img)
    cv2.imshow('IMAGEN EN ESCALA DE GRISES', imgG)
    cv2.imshow('OPERADOR IDENTIDAD', O_Identidad)
    cv2.imshow('OPERADOR INVERSO O NEGATIVO', O_inverso_o_negativo)
    cv2.imshow('OPERADOR INVERSO O NEGATIVO (BGR)', O_inverso_o_negativo_RGB)
    cv2.imshow('OPERADOR UMBRAL (BINARIZACION)', O_umbral)
    cv2.imshow('OPERADOR UMBRAL (BINARIZACION NEGATIVA)', O_umbral_inv)
    cv2.imshow('OPERADOR INTERVALO DE UMBRAL BINARIO', O_intervalo_umbral)
    cv2.imshow('OPERADOR INTERVALO DE UMBRAL BINARIO INVERTIDO', O_intervalo_umbral_inv)
    cv2.imshow('OPERADOR UMBRAL ESCALA DE GRISES', O_escala_gris)
    cv2.imshow('OPERADOR UMBRAL DE ESCALA DE GRISES INVERTIDO', O_escala_gris_inv)
    cv2.imshow('OPERADOR DE EXTENSIÓN', O_extension)

    if cv2.waitKey(1) & 0xFF == ord("q"):
        break

cv2.destroyAllWindows()



