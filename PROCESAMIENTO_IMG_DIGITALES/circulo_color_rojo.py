import cv2
import numpy as np

# Inicializar la captura de video desde la camara
cap = cv2.VideoCapture(0)

while True:
    # Capturar fotograma por fotograma
    ret, frame = cap.read()
    
    if not ret:
        break
    
    # Convertir el fotograma a espacio de color HSV
    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
    # Definir los rangos de color para el rojo en HSV
    lower_red = np.array([0, 100, 100])
    upper_red = np.array([10, 255, 255])
    
    # Filtrar el color rojo en el fotograma
    mask = cv2.inRange(hsv_frame, lower_red, upper_red)
    
    # Aplicar desenfoque para eliminar el ruido
    blur_mask = cv2.medianBlur(mask, 5)
    
    # Detectar circulos usando la transformada de Hough
    circles = cv2.HoughCircles(blur_mask, cv2.HOUGH_GRADIENT, dp=1, minDist=50,
                               param1=50, param2=30, minRadius=5, maxRadius=1000)
    
    # Verificacion del circulo de color rojo
    circulo_rojo_detectado = False
    
    # Verificar si se detectaron circulos
    if circles is not None:
        # Convertir los parametros a enteros
        circles = np.round(circles[0, :]).astype("int")
        
        # Obtener el tamaño de la máscara
        mask_altura, mask_ancho = mask.shape
        
        # Dibujar los circulos detectados
        for (x, y, r) in circles:
            # Verificar si el centro del circulo esta dentro de los limites de la mascara
            if 0 <= x < mask_ancho and 0 <= y < mask_altura:
                # Verificar si el centro del circulo es rojo
                if mask[y, x] == 255:
                    cv2.circle(frame, (x, y), r, (0, 255, 0), 2)  # Dibujar el circulo
                    cv2.circle(frame, (x, y), 2, (0, 0, 255), 3)  # Dibujar el centro del circulo
                    circulo_rojo_detectado = True
    
    # Imprimir el mensaje correspondiente
    if circulo_rojo_detectado:
        print("Circulo de color rojo detectado")
    else:
        print("Ningun circulo de color rojo detectado")
    
    # Mostrar el fotograma con los circulos detectados
    cv2.imshow("Circulos detectados", frame)
    
    # Detener el bucle si se presiona la tecla 'm'
    if cv2.waitKey(1) & 0xFF == ord('m'):
        break

# Liberar la captura de video y cerrar todas las ventanas
cap.release()
cv2.destroyAllWindows()
