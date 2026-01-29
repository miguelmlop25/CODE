import cv2
import numpy as np
import RPi.GPIO as GPIO
import time

# Configuración de pines GPIO
GPIO.setmode(GPIO.BCM)

# Definición de pines para los servomotores
servo_base_pin = 17
servo_brazo_pin = 27
servo_pinza_pin = 22
servo_rotacion_pin = 23

# Configuración de los pines GPIO como salidas
GPIO.setup(servo_base_pin, GPIO.OUT)
GPIO.setup(servo_brazo_pin, GPIO.OUT)
GPIO.setup(servo_pinza_pin, GPIO.OUT)
GPIO.setup(servo_rotacion_pin, GPIO.OUT)

# Definición de los objetos de color y sus posiciones
OBJETOS = {'verde': {'posicion': 60, 'pinza': False},
           'amarillo': {'posicion': 0, 'pinza': True},
           'azul': {'posicion': -60, 'pinza': False}}

# Función para controlar los servomotores
def mover_servo(pin, angulo):
    duty = angulo / 18 + 2
    GPIO.output(pin, True)
    pwm = GPIO.PWM(pin, 50)
    pwm.start(duty)
    time.sleep(1)
    pwm.stop()

# Función para clasificar los objetos por color
def clasificar_objeto(color):
    if color == 'verde':
        # Mover el brazo a la posición del objeto verde
        mover_servo(servo_base_pin, 90 - OBJETOS['verde']['posicion'])
        time.sleep(1)
        # Bajar la pinza para recoger el objeto
        if OBJETOS['verde']['pinza']:
            GPIO.output(servo_pinza_pin, GPIO.HIGH)
            time.sleep(1)
            # Levantar el objeto con la pinza
            GPIO.output(servo_pinza_pin, GPIO.LOW)
            time.sleep(1)
    elif color == 'amarillo':
        # Mover el brazo a la posición del objeto amarillo
        mover_servo(servo_base_pin, 90 - OBJETOS['amarillo']['posicion'])
        time.sleep(1)
        # Abrir la pinza para soltar el objeto
        if OBJETOS['amarillo']['pinza']:
            GPIO.output(servo_pinza_pin, GPIO.LOW)
            time.sleep(1)
    elif color == 'azul':
        # Mover el brazo a la posición del objeto azul
        mover_servo(servo_base_pin, 90 - OBJETOS['azul']['posicion'])
        time.sleep(1)
        # Bajar el brazo para dejar caer el objeto
        if OBJETOS['azul']['pinza']:
            GPIO.output(servo_brazo_pin, GPIO.HIGH)
            time.sleep(1)
            GPIO.output(servo_brazo_pin, GPIO.LOW)
            time.sleep(1)

# Configuración de la cámara
cap = cv2.VideoCapture(0)

# Definición de rangos de colores
amarilloBajo = np.array([15, 100, 20], np.uint8)
amarilloAlto = np.array([45, 255, 255], np.uint8)

# Bucle principal
while True:
    ret, frame = cap.read()
    if ret:
        # Convertir el fotograma a espacio de color HSV
        frameHSV = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
        
        # Aplicar máscara amarilla
        maskAmarillo = cv2.inRange(frameHSV, amarilloBajo, amarilloAlto)
        
        # Encontrar contornos de objetos amarillos
        contornos, _ = cv2.findContours(maskAmarillo, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)
        
        # Clasificar objetos por color y realizar acciones
        for c in contornos:
            area = cv2.contourArea(c)
            if area > 3000:
                M = cv2.moments(c)
                if M["m00"] == 0:
                    M["m00"] = 1
                x = int(M["m10"] / M["m00"])
                y = int(M['m01'] / M['m00'])
                # Determinar el color del objeto
                color = 'amarillo'  # Asignar temporalmente el color amarillo
                # Llamar a la función para clasificar y realizar acciones según el color
                clasificar_objeto(color)

# Liberar recursos
cap.release()
cv2.destroyAllWindows()
GPIO.cleanup()
