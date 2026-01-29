# DETECTAR EL COLOR CAFE
import cv2 
import numpy as np 
 
cap = cv2.VideoCapture(0) 
 
while True: 
    ret, frame = cap.read() 
    if not ret: 
        break 
 
    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV) 

    # Definir el rango de color café
    lower_brown = np.array([0, 50, 50]) 
    upper_brown = np.array([30, 255, 255])
     
    mask = cv2.inRange(hsv_frame, lower_brown, upper_brown) 
 
    cv2.imshow("Original", frame) 
    cv2.imshow("DETECCION DE COLOR CAFE", mask) 

    if cv2.waitKey(1) & 0xFF == ord("S"): 
        break 
 
cap.release() 
cv2.destroyAllWindows()

