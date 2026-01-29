# DETECTA COLOR VERDE
import cv2
import numpy as np

cap = cv2.VideoCapture(0) 

while True: 
    ret, frame = cap.read()
    if not ret:
        break
   
    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
    lower_green = np.array([40, 40, 40])
    upper_green = np.array([80, 255, 255])
    
    mask = cv2.inRange(hsv_frame, lower_green, upper_green)
   
    cv2.imshow("Original", frame)
    cv2.imshow("DETECCION DE COLOR VERDE", mask)
    
    if cv2.waitKey(1) & 0xFF == ord('S'):
        break

cap.release()
cv2.destroyAllWindows()
