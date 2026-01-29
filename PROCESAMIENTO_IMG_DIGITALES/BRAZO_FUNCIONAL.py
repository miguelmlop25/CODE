import cv2
import numpy as np

cap = cv2.VideoCapture(0)

while True:
    ret, frame = cap.read()
    if not ret:
        break
   
    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
    # Rango de color rojo
    lower_red = np.array([0, 100, 100])
    upper_red = np.array([10, 255, 255])
    lower_red2 = np.array([160, 100, 100])
    upper_red2 = np.array([179, 255, 255])
    
    # Rango de color amarillo
    lower_yellow = np.array([20, 100, 100])
    upper_yellow = np.array([30, 255, 255])
    
    # Rango de color verde
    lower_green = np.array([45, 100, 100])
    upper_green = np.array([75, 255, 255])
    
    # Rango de color azul
    lower_blue = np.array([90, 100, 100])
    upper_blue = np.array([130, 255, 255])
    
    # Máscaras
    mask_red1 = cv2.inRange(hsv_frame, lower_red, upper_red)
    mask_red2 = cv2.inRange(hsv_frame, lower_red2, upper_red2)
    mask_yellow = cv2.inRange(hsv_frame, lower_yellow, upper_yellow)
    mask_green = cv2.inRange(hsv_frame, lower_green, upper_green)
    mask_blue = cv2.inRange(hsv_frame, lower_blue, upper_blue)
    
    # Combinar máscaras de rojo
    mask_red = mask_red1 + mask_red2
    
    # Combinar máscaras de color
    mask = mask_red + mask_yellow + mask_green + mask_blue
    
    # Detección de color
    if np.sum(mask_red) > 0:
        print("ROJO")
    elif np.sum(mask_yellow) > 0:
        print("AMARILLO")
    elif np.sum(mask_green) > 0:
        print("VERDE")
    elif np.sum(mask_blue) > 0:
        print("AZUL")
    else:
        print("NINGÚN COLOR DETECTADO")
    
    cv2.imshow("Original", frame)
    cv2.imshow("DETECCION DE COLOR", mask)
    
    if cv2.waitKey(1) & 0xFF == ord('s'):
        break

cap.release()
cv2.destroyAllWindows()
