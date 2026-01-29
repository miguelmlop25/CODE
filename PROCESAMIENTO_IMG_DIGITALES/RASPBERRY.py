from gpiozero import AngularServo
from time import sleep
import cv2
import numpy as np

# Funcion para realizar el movimiento del brazo cuando se detecta un color
def move_arm(color):
    if color == "amarillo":
        servo = AngularServo(24, min_pulse_width=0.0006, max_pulse_width=0.0023)
        altura2 = AngularServo(2, min_pulse_width=0.0006, max_pulse_width=0.0023)
        servo.angle = 30
        sleep(2)
        altura2.angle = 80
        sleep(2)
        servo.angle = -50
        sleep(2)
        altura2.angle = 30
        sleep(2)
        
        base = AngularServo(18, min_angle=-180, max_angle=180, min_pulse_width=0.0009, max_pulse_width=0.0028)  # Base
        base.angle = 180 # Gira para la izquierda
        sleep(2)
        servo.angle = 30 #Abrir garra en 2 segundos
        sleep(2)
         
         
    # Agrega mas condiciones para otros colores y movimientos aqui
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
        # Agrega mas colores y rangos aqui
        # Ejemplo:
        # "otro_color": ([...], [...]),
    }
    for color, (lower, upper) in colors.items():
        mask = cv2.inRange(hsv_frame, np.array(lower), np.array(upper))
        if np.sum(mask) > 0:  # Si se detecta el color
            return color
    return None  # Si no se detecta ningun color de interes

# Inicializar la camara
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

    if cv2.waitKey(1) & 0xFF == ord('q'):
        break

# Liberar recursos
cap.release()
cv2.destroyAllWindows()