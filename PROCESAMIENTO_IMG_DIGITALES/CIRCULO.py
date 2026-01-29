import cv2
import numpy as np

def detectar_circulo_azul(frame):
    # Convertir la imagen a espacio de color HSV
    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
    # Definir el rango de color azul
    lower_blue = np.array([90, 100, 100])
    upper_blue = np.array([130, 255, 255])
    
    # Crear una máscara para el color azul
    mask_blue = cv2.inRange(hsv_frame, lower_blue, upper_blue)
    
    # Aplicar operaciones morfológicas para eliminar el ruido
    kernel = np.ones((5, 5), np.uint8)
    mask_blue = cv2.morphologyEx(mask_blue, cv2.MORPH_OPEN, kernel)
    mask_blue = cv2.morphologyEx(mask_blue, cv2.MORPH_CLOSE, kernel)
    
    # Encontrar los contornos de los objetos azules
    contours, _ = cv2.findContours(mask_blue, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)
    
    # Buscar el círculo de mayor radio entre los contornos encontrados
    max_radius = 0
    max_circle = None
    for contour in contours:
        area = cv2.contourArea(contour)
        if area > 1000:  # Filtrar contornos pequeños para eliminar ruido
            (x, y), radius = cv2.minEnclosingCircle(contour)
            if radius > max_radius:
                max_radius = radius
                max_circle = (x, y, radius)
    
    return max_circle

cap = cv2.VideoCapture(0)

while True:
    ret, frame = cap.read()
    if not ret:
        break
    
    circle = detectar_circulo_azul(frame)
    
    if circle is not None:
        x, y, radius = circle
        cv2.circle(frame, (int(x), int(y)), int(radius), (0, 255, 0), 2)  # Dibujar el círculo detectado en verde
    
    cv2.imshow("Detección de Círculo Azul", frame)
    
    if cv2.waitKey(1) & 0xFF == ord('s'):
        break

cap.release()
cv2.destroyAllWindows()