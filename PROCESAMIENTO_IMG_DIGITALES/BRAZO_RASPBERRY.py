import cv2
import numpy as np
from gpiozero import AngularServo
from time import sleep 

# Inicialización de los servomotores
servo_11 = AngularServo(15, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000)  # PARTE DE ABAJO SERVOMOTOR PIN 15
servo_22 = AngularServo(10, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000)  # GARRA SERVOMOTOR PIN 10
servo_33 = AngularServo(18, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000)  # SUBE Y BAJA PARTE DERECHA 
servo_44 = AngularServo(14, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000)  # SUBE Y BAJA PARTE IZQUIERDA

def mover_servo_lentamente(servo, angulo_inicial, angulo_final, pasos, duracion):
    angle_delta = (angulo_final - angulo_inicial) / pasos
    for _ in range(pasos):
        angulo_inicial += angle_delta
        servo.angle = angulo_inicial
        sleep(duracion / pasos)

# Inicialización de la cámara
cap = cv2.VideoCapture(0)

while True:
    ret, frame = cap.read()
    if not ret:
        break

    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
    # Rango de color rojo
    lower_red1 = np.array([0, 100, 100])
    upper_red1 = np.array([10, 255, 255])
    lower_red2 = np.array([160, 100, 100])
    upper_red2 = np.array([179, 255, 255])
    
    mask_red1 = cv2.inRange(hsv_frame, lower_red1, upper_red1)
    mask_red2 = cv2.inRange(hsv_frame, lower_red2, upper_red2)
    mask_red = mask_red1 + mask_red2

    # Rango de color amarillo
    lower_yellow = np.array([20, 100, 100])
    upper_yellow = np.array([30, 255, 255])
    
    mask_yellow = cv2.inRange(hsv_frame, lower_yellow, upper_yellow)

    
    # Rango de color verde
    lower_green = np.array([40, 40, 40])
    upper_green = np.array([80, 255, 255])
    
    mask_green = cv2.inRange(hsv_frame, lower_green, upper_green)





    # Muestra las imágenes en las ventanas correspondientes
    cv2.imshow("Original", frame)
    cv2.imshow("DETECCION DE COLOR ROJO", mask_red)
    cv2.imshow("DETECCION DE COLOR AMARILLO", mask_yellow)
    cv2.imshow("DETECCION DE COLOR VERDE", mask_green)

    
    # Realiza acciones según el color detectado
    if cv2.waitKey(1) & 0xFF == ord('s'):  # Presiona 's' para salir
        break
    elif cv2.countNonZero(mask_red) > 1000:  # Si detecta color rojo
        #  PUNTO ONCIIAL
        servo_11.angle = 90 # regresa al punto inicial
        sleep(2)
        servo_33.angle = -70 # Sube el brazo
        sleep(2)
        servo_22.angle = -10 # Abre
        sleep(2) 
        servo_44.angle = -55 # Levanta
        sleep(2)   
        # FIN

        # Movimientos correspondientes al color rojo
        servo_33.angle = -8
        sleep(2)   
        servo_22.angle = 90
        sleep(2)   
        servo_33.angle = -50
        sleep(2)   
        servo_44.angle = 5
        sleep(2)   
        mover_servo_lentamente(servo_11, 90, -28, 20, 20)
        sleep(2)
        servo_44.angle = -25
        sleep(2)
        servo_33.angle = -30
        sleep(2)
        servo_22.angle = -10
        sleep(2)
        servo_44.angle = 5
        sleep(2)
        servo_33.angle = -50
        sleep(4)

        #PUNTO INICIAL
        servo_11.angle = 90 # regresa al punto inicial
        sleep(2)
        servo_33.angle = -70 # Sube el brazo
        sleep(2)
        servo_22.angle = -10 # Abre
        sleep(2) 
        servo_44.angle = -55 # Levanta
        sleep(10)   
        # FIN 

    elif cv2.countNonZero(mask_yellow) > 1000:  # Si detecta color amarillo
        #  PUNTO ONCIIAL
        servo_11.angle = 90 # regresa al punto inicial
        sleep(2)
        servo_33.angle = -70 # Sube el brazo
        sleep(2)
        servo_22.angle = -10 # Abre
        sleep(2) 
        servo_44.angle = -55 # Levanta
        sleep(2)   
        # FIN

        # Movimientos correspondientes al color amarillo
        servo_33.angle = -8
        sleep(2)   
        servo_22.angle = 90
        sleep(2)   
        servo_33.angle = -50
        sleep(2)   
        servo_44.angle = 5
        sleep(2)   
        mover_servo_lentamente(servo_11, 90, -35, 20, 20)
        sleep(2)
        servo_44.angle = -25
        sleep(2)
        servo_33.angle = -30
        sleep(2)
        servo_22.angle = -10
        sleep(2)
        servo_44.angle = 5
        sleep(2)
        servo_33.angle = -50
        sleep(4)
    
        #PUNTO INICIAL
        servo_11.angle = 90 # regresa al punto inicial
        sleep(2)
        servo_33.angle = -70 # Sube el brazo
        sleep(2)
        servo_22.angle = -10 # Abre
        sleep(2) 
        servo_44.angle = -55 # Levanta
        sleep(10)   
        # FIN 

    elif cv2.countNonZero(mask_green) > 1000:  # Si detecta color verde
        #  PUNTO ONCIIAL
        servo_11.angle = 90 # regresa al punto inicial
        sleep(2)
        servo_33.angle = -70 # Sube el brazo
        sleep(2)
        servo_22.angle = -10 # Abre
        sleep(2) 
        servo_44.angle = -55 # Levanta
        sleep(2)   
        # FIN

        # Movimientos correspondientes al color verde
        servo_33.angle = -8
        sleep(2)   
        servo_22.angle = 90
        sleep(2)   
        servo_33.angle = -50
        sleep(2)   
        servo_44.angle = 5
        sleep(2)   
        mover_servo_lentamente(servo_11, 90, -15, 20, 20)  # va hacia caja VERDE
        sleep(2)
        servo_44.angle = -25
        sleep(2)
        servo_33.angle = -30
        sleep(2)
        servo_22.angle = -10
        sleep(2)
        servo_44.angle = 5
        sleep(2)
        servo_33.angle = -50
        sleep(4)

        #PUNTO INICIAL
        servo_11.angle = 90 # regresa al punto inicial
        sleep(2)
        servo_33.angle = -70 # Sube el brazo
        sleep(2)
        servo_22.angle = -10 # Abre
        sleep(2) 
        servo_44.angle = -55 # Levanta
        sleep(10)   
        # FIN 
    else:
        pass    


# Liberar recursos
cap.release()
cv2.destroyAllWindows()
