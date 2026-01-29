from gpiozero import AngularServo
from time import sleep 
import cv2
import numpy as np

# PARTE DE ABAJO DEL BRAZO
P_servo_1 = AngularServo(9, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 
# MOVIMIENTO DE LA GARRA
P_servo_2 = AngularServo(11, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 
# BRAZO SERVO DE LA DERECHA 
P_servo_3 = AngularServo(8, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 
# BRAZO SERVO DE LA IZQUIERDA
P_servo_4 = AngularServo(7, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 

# Función para girar todo el brazo lentamente
def mover_servo_lentamente(servo, angulo_inicial, angulo_final, pasos, duracion):
    angulo_delta = (angulo_final - angulo_inicial) / pasos
    for _ in range(pasos):
        angulo_inicial += angulo_delta
        servo.angle = angulo_inicial
        sleep(duracion / pasos)

# Inicia captura de video
cap = cv2.VideoCapture(0)

# Ciclo while para realizar la detección de color y mover el brazo según el color detectado
while True:
    ret, frame = cap.read()
    if not ret:
        break
   
    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
    # Rango de color ROJO
    lower_red = np.array([0, 100, 100])
    upper_red = np.array([10, 255, 255])
    lower_red2 = np.array([160, 100, 100])
    upper_red2 = np.array([179, 255, 255])
    
    # Rango de color AMARILLO
    lower_yellow = np.array([20, 100, 100])
    upper_yellow = np.array([30, 255, 255])
    
    # Rango de color VERDE
    lower_green = np.array([45, 100, 100])
    upper_green = np.array([75, 255, 255])
    
    # Rango de color AZUL
    lower_blue = np.array([90, 100, 100])
    upper_blue = np.array([130, 255, 255])
    
    # Máscaras
    mask_red1 = cv2.inRange(hsv_frame, lower_red, upper_red)
    mask_red2 = cv2.inRange(hsv_frame, lower_red2, upper_red2)
    mask_yellow = cv2.inRange(hsv_frame, lower_yellow, upper_yellow)
    mask_green = cv2.inRange(hsv_frame, lower_green, upper_green)
    mask_blue = cv2.inRange(hsv_frame, lower_blue, upper_blue)
    
    # Combinar máscaras del color rojo
    mask_red = mask_red1 + mask_red2
    
    # Combinar máscaras de color
    mask = mask_red + mask_yellow + mask_green + mask_blue
    
    # Detección de color y definición del movimiento de los servomotores
    if np.sum(mask_red) > 0:
        print("Color detectado: ROJO")
        # Movimientos del brazo para colocarlo en la posición inicial
        P_servo_1.angle = 90 # gira el brazo frente al cubo
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra
        sleep(2) 
        P_servo_4.angle = -55 # Baja el brazo, servo izquierdo
        sleep(2)   
        # Fin del movimiento inicial
   
        # Movimientos para recojer un cubo de color ROJO y llevarlo a su caja
        P_servo_3.angle = -8 # Baja el brazo para recojer el cubo
        sleep(2)   
        P_servo_2.angle = 10 # Cierra la garra y recoje el cubo
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(2)   
        P_servo_4.angle = 5 # Sube el brazo, servo izquierdo
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, -10, 20, 20)  # Gira el brazo hacia la caja roja
        sleep(2)
        P_servo_4.angle = -25 # Baja el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -30 # Estira el brazo para alcanzar la caja, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra y suelta el cubo en su caja
        sleep(2)
        P_servo_4.angle = 5 # Levanta el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(5)

    elif np.sum(mask_yellow) > 0:
        print("Color detectado: AMARILLO")
        # Movimientos del brazo para colocarlo en la posición inicial
        P_servo_1.angle = 90 # gira el brazo frente al cubo
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra
        sleep(2) 
        P_servo_4.angle = -55 # Baja el brazo, servo izquierdo
        sleep(2)   
        # Fin del movimiento inicial
  
        # Movimientos para recojer un cubo de color AMARILLO y llevarlo a su caja
        P_servo_3.angle = -8 # Baja el brazo para recojer el cubo
        sleep(2)   
        P_servo_2.angle = 10 # Cierra la garra y recoje el cubo
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(2)   
        P_servo_4.angle = 5 # Sube el brazo, servo izquierdo
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, -35, 20, 20)  # Gira el brazo hacia la caja amarilla
        sleep(2)
        P_servo_4.angle = -25 # Baja el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -30 # Estira el brazo para alcanzar la caja, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra y suelta el cubo en su caja
        sleep(2)
        P_servo_4.angle = 5 # Levanta el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(5)

    elif np.sum(mask_green) > 0:
        print("Color detectado: VERDE")
        # Movimientos del brazo para colocarlo en la posición inicial
        P_servo_1.angle = 90 # gira el brazo frente al cubo
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra
        sleep(2) 
        P_servo_4.angle = -55 # Baja el brazo, servo izquierdo
        sleep(2)   
        # Fin del movimiento inicial
  
        # Movimientos para recojer un cubo de color VERDE y llevarlo a su caja
        P_servo_3.angle = -8 # Baja el brazo para recojer el cubo
        sleep(2)   
        P_servo_2.angle = 10 # Cierra la garra y recoje el cubo
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(2)   
        P_servo_4.angle = 5 # Sube el brazo, servo izquierdo
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, 20, 20, 20)  # Gira el brazo hacia la caja verde
        sleep(2)
        P_servo_4.angle = -25 # Baja el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -30 # Estira el brazo para alcanzar la caja, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra y suelta el cubo en su caja
        sleep(2)
        P_servo_4.angle = 5 # Levanta el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(5)

    elif np.sum(mask_blue) > 0:
        print("Color detectado: AZUL")
        # Movimientos del brazo para colocarlo en la posición inicial
        P_servo_1.angle = 90 # gira el brazo frente al cubo
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra
        sleep(2) 
        P_servo_4.angle = -55 # Baja el brazo, servo izquierdo
        sleep(2)   
        # Fin del movimiento inicial
  
        # Movimientos para recojer un cubo de color AZUL y llevarlo a su caja
        P_servo_3.angle = -8 # Baja el brazo para recojer el cubo
        sleep(2)   
        P_servo_2.angle = 10 # Cierra la garra y recoje el cubo
        sleep(2)   
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(2)   
        P_servo_4.angle = 5 # Sube el brazo, servo izquierdo
        sleep(2)   
        mover_servo_lentamente(P_servo_1, 90, 48, 20, 20)  # Gira el brazo hacia la caja azul
        sleep(2)
        P_servo_4.angle = -35 # Baja el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -25 # Estira el brazo para alcanzar la caja, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra y suelta el cubo en su caja
        sleep(2)
        P_servo_4.angle = 5 # Levanta el brazo, servo izquierdo
        sleep(2)
        P_servo_3.angle = -50 # Sube el brazo, servo derecho
        sleep(5)

    else:
        print("NINGÚN COLOR DETECTADO DISPONIBLE") # Mensaje establecido en caso de no detectar alguno de los 4 colores
        # Movimientos del brazo para colocarlo en la posición inicial
        P_servo_1.angle = 90 # gira el brazo frente al cubo
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo, servo derecho
        sleep(2)
        P_servo_2.angle = -40 # Abre la garra
        sleep(2) 
        P_servo_4.angle = -55 # Baja el brazo, servo izquierdo
        sleep(30)   
        # Fin del movimiento inicial
    
    cv2.imshow("VISTA ORIGINAL", frame)  # Vista original de la cámara 
    cv2.imshow("VISTA CON LA DETECCION DE COLOR", mask) # Vista de la máscara con el color detectado 
    
    # Finaliza el programa si se escribe la letra "m"
    if cv2.waitKey(1) & 0xFF == ord('m'):
        break

cap.release()
cv2.destroyAllWindows()
