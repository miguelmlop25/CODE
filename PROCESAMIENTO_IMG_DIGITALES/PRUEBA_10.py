from gpiozero import AngularServo
from time import sleep 
import cv2
import numpy as np


# PARTE DE ABAJO SERVOMOTOR PIN 15
P_servo_1 = AngularServo(9, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 15
# GARRA SERVOMOTOR PIN 19  
P_servo_2 = AngularServo(11, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 10
# SUBE Y BAJA PARTE DERECHA 
P_servo_3 = AngularServo(8, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 18
# SUBE Y BAJA PARTE IZQUIERDA
P_servo_4 = AngularServo(7, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 14

def mover_servo_lentamente(servo, angulo_inicial, angulo_final, pasos, duracion):
    angle_delta = (angulo_final - angulo_inicial) / pasos
    for _ in range(pasos):
        angulo_inicial += angle_delta
        servo.angle = angulo_inicial
        sleep(duracion / pasos)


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
        #  PUNTO ONCIIAL
        P_servo_1.angle = 90 # regresa al punto inicial
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2) 
        P_servo_4.angle = -55 # Levanta
        sleep(2)   
        # FIN
   
        # ROJO
        P_servo_3.angle = -8 # Baja y deja el cuadro en su lugar
        sleep(2)   
        P_servo_2.angle = 10 # Cierra
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo
        sleep(2)   
        P_servo_4.angle = 5 # Levanta
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, -10, 20, 20)  # va hacia caja amarilla
        sleep(2)
        P_servo_4.angle = -25 # Baja y deja el cuadro en su lugar
        sleep(2)
        P_servo_3.angle = -30 # Baja el brazo para recojer cuadrito
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2)
        P_servo_4.angle = 5 # Levanta
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo
        sleep(5)
        # FIN ROJO    

    elif np.sum(mask_yellow) > 0:
        print("AMARILLO")
        #  PUNTO ONCIIAL
        P_servo_1.angle = 90 # regresa al punto inicial
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2) 
        P_servo_4.angle = -55 # Levanta
        sleep(2)   
        # FIN
  
        # AMARILLO
        P_servo_3.angle = -8 # Baja y deja el cuadro en su lugar
        sleep(2)   
        P_servo_2.angle = 10 # Cierra
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo
        sleep(2)   
        P_servo_4.angle = 5 # Levanta
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, -35, 20, 20)  # va hacia caja amarilla
        sleep(2)
        P_servo_4.angle = -25 # Baja y deja el cuadro en su lugar
        sleep(2)
        P_servo_3.angle = -30 # Baja el brazo para recojer cuadrito
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2)
        P_servo_4.angle = 5 # Levanta
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo
        sleep(5)
        # FIN AMARILLO

    elif np.sum(mask_green) > 0:
        print("VERDE")
        #  PUNTO ONCIIAL
        P_servo_1.angle = 90 # regresa al punto inicial
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2) 
        P_servo_4.angle = -55 # Levanta
        sleep(2)   
        # FIN
  
        # VERDE
        P_servo_3.angle = -8 # Baja y deja el cuadro en su lugar
        sleep(2)   
        P_servo_2.angle = 10 # Cierra
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo
        sleep(2)   
        P_servo_4.angle = 5 # Levanta
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, 20, 20, 20)  # va hacia caja amarilla
        sleep(2)
        P_servo_4.angle = -25 # Baja y deja el cuadro en su lugar
        sleep(2)
        P_servo_3.angle = -30 # Baja el brazo para recojer cuadrito
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2)
        P_servo_4.angle = 5 # Levanta
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo
        sleep(5)
        # FIN VERDE

    elif np.sum(mask_blue) > 0:
        print("AZUL")
        #  PUNTO ONCIIAL
        P_servo_1.angle = 90 # regresa al punto inicial
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2) 
        P_servo_4.angle = -55 # Levanta
        sleep(2)   
        # FIN
  
        # AZUL
        P_servo_3.angle = -8 # Baja y deja el cuadro en su lugar
        sleep(2)   
        P_servo_2.angle = 10 # Cierra
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo
        sleep(2)   
        P_servo_4.angle = 5 # Levanta
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, 48, 20, 20)  # va hacia caja amarilla
        sleep(2)
        P_servo_4.angle = -35 # Baja y deja el cuadro en su lugar
        sleep(2)
        P_servo_3.angle = -25 # Baja el brazo para recojer cuadrito
        sleep(2)
        P_servo_2.angle = -40 # Abre
        sleep(2)
        P_servo_4.angle = 5 # Levanta
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo
        sleep(5)
        # FIN AZUL

    else:
        print("NINGÚN COLOR DETECTADO")
    
    cv2.imshow("Original", frame)
    cv2.imshow("DETECCION DE COLOR", mask)
    
    if cv2.waitKey(1) & 0xFF == ord('m'):
        break

cap.release()
cv2.destroyAllWindows()
