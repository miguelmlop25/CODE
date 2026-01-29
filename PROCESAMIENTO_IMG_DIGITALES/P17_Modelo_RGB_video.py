import cv2
import numpy as np

def color_RGB(frame, color):

    b, g, r = cv2.split(frame)
    
    if color == 'azul':
        frame[:, :, 1] = 0
        frame[:, :, 2] = 0

    elif color == 'verde':
        frame[:, :, 0] = 0
        frame[:, :, 2] = 0

    elif color == 'rojo':
        frame[:, :, 0] = 0
        frame[:, :, 1] = 0
    
    return frame

cap = cv2.VideoCapture(0) 

while True: 
    ret, frame = cap.read()
    if not ret:
        break
    
    cv2.imshow("Original", frame)
    
    azul = color_RGB(frame.copy(), 'azul')
    verde = color_RGB(frame.copy(), 'verde')
    rojo = color_RGB(frame.copy(), 'rojo')

    cv2.imshow('Azul', azul)
    cv2.imshow('Verde', verde)
    cv2.imshow('Rojo', rojo)
    
    if cv2.waitKey(1) & 0xFF == ord('S'):
        break

cap.release()
cv2.destroyAllWindows()