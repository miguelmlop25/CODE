import cv2
import numpy as np
from gpiozero import AngularServo
from time import sleep

P_servo_1 = AngularServo(9, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 15
P_servo_2 = AngularServo(11, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 10
P_servo_3 = AngularServo(8, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 18
P_servo_4 = AngularServo(7, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) # 14



# Funcion para realizar el movimiento del brazo cuando se detecta un color
def move_arm(color):
    if color == "amarillo":    
        print("AMARILLO")
        #  PUNTO ONCIIAL
        P_servo_1.angle = 90 
        sleep(2)
        P_servo_3.angle = -70 
        sleep(2)
        P_servo_2.angle = -10 
        sleep(2) 
        P_servo_4.angle = -55 
        sleep(2)   
        # FIN
  
    elif color == "rojo":
        print("ROJO")
        #  PUNTO ONCIIAL
        P_servo_1.angle = 90 # regresa al punto inicial
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo
        sleep(2)
        P_servo_2.angle = -10 # Abre
        sleep(2) 
        P_servo_4.angle = -55 # Levanta
        sleep(2)   
        # FIN

    elif color == "azul":
        print("AZUL")
        #  PUNTO ONCIIAL
        P_servo_1.angle = 90 # regresa al punto inicial
        sleep(2)
        P_servo_3.angle = -70 # Sube el brazo
        sleep(2)
        P_servo_2.angle = -10 # Abre
        sleep(2) 
        P_servo_4.angle = -55 # Levanta
        sleep(2)   
        # FIN        

    
    # Agrega más condiciones para otros colores y movimientos aquí
    # Ejemplo:
    # elif color == "otro_color":
    #     # Movimiento para el otro color
    #     ...

# Funcion para detectar y devolver el color dominante en la imagen
def detect_color(frame):
    hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    # Definir rangos de color para cada color deseado
    colors = {
        "amarillo": ([20, 100, 100], [30, 255, 255]),
        "rojo": ([0, 100, 100], [10, 255, 255]),  # Ejemplo de rango para el color rojo
        "azul": ([90, 100, 100], [120, 255, 255]),  # Ejemplo de rango para el color azul
    }
    for color, (lower, upper) in colors.items():
        mask = cv2.inRange(hsv_frame, np.array(lower), np.array(upper))
        if np.sum(mask) > 0:  # Si se detecta el color
            return color
    return None  # Si no se detecta ningun color de interés

# Inicializar la cámara
cap = cv2.VideoCapture(0)

while True:
    ret, frame = cap.read()
    if not ret:
        break

    # Detectar color en el frame actual
    color = detect_color(frame)

    # Mostrar frame original
    cv2.imshow("original", frame)


    if color:
        print("Color detectado:", color)
        # Realizar movimiento del brazo correspondiente al color detectado
        move_arm(color)
        # Si se ha realizado un movimiento, esperar un tiempo antes de continuar
        sleep(2)

    if cv2.waitKey(1) & 0xFF == ord('m'):
        break

# Liberar recursos
cap.release()
cv2.destroyAllWindows()


