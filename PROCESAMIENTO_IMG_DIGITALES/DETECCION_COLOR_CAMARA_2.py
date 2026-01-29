#DETECTAR EL COLOR ROJO
import cv2
import numpy as np

cap=cv2.VideoCapture(0) 
while True: 
    ret, frame=cap.read()
    if not ret:
        break
   
    hsv_frame=cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
    lower_red=np.array([0, 100, 100])
    upper_red=np.array([10, 255, 255])
    lower_red2=np.array([160, 100, 100])
    upper_red2=np.array([179, 255, 255])
    
    mask1=cv2.inRange(hsv_frame, lower_red, upper_red)
    mask2=cv2.inRange(hsv_frame, lower_red2, upper_red2)
    masking=mask1+mask2
   
    cv2.imshow("Original", frame)
    cv2.imshow("DETECION DE COLOR ROJO", masking)
    
    if cv2.waitKey(1) &0xFF==ord('S'):
        break

cap.release()
cv2.destroyAllWindows()

