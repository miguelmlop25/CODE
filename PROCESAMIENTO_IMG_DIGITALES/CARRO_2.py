import RPi.GPIO as GPIO
import time

# Configuracion del modo de los pines
GPIO.setmode(GPIO.BCM)
GPIO.setwarnings(False)

# Pines para el control del primer motor
motor1_1 = 2
motor1_2 = 3

# Pines para el control del segundo motor
motor2_3 = 14
motor2_4 = 15

# Pines para el control del tercer motor
motor3_5 = 7
motor3_6 = 8

# Pines para el control del cuarto motor
motor4_7 = 5
motor4_8 = 6

# Pin para controlar el servo motor
servo_pin = 9

# Pines para el sensor ultrasónico
GPIO_TRIGGER = 18
GPIO_ECHO = 17

# Configuracion de los pines del primer, segundo, tercer y cuarto motor como salidas
GPIO.setup(motor1_1, GPIO.OUT)
GPIO.setup(motor1_2, GPIO.OUT)
GPIO.setup(motor2_3, GPIO.OUT)
GPIO.setup(motor2_4, GPIO.OUT)
GPIO.setup(motor3_5, GPIO.OUT)
GPIO.setup(motor3_6, GPIO.OUT)
GPIO.setup(motor4_7, GPIO.OUT)
GPIO.setup(motor4_8, GPIO.OUT)


# Configuracion del pin del servo motor como salida
GPIO.setup(servo_pin, GPIO.OUT)

# Configuracion de los pines del sensor ultrasónico, entrada y salida
GPIO.setup(GPIO_TRIGGER, GPIO.OUT)
GPIO.setup(GPIO_ECHO, GPIO.IN)


# Movimientos del carro
# El carro avanza hacia adelante
def avanzar_hacia_adelante():
    GPIO.output(motor1_1, GPIO.HIGH)
    GPIO.output(motor1_2, GPIO.LOW)
    GPIO.output(motor2_3, GPIO.HIGH)
    GPIO.output(motor2_4, GPIO.LOW)
    GPIO.output(motor3_5, GPIO.LOW)
    GPIO.output(motor3_6, GPIO.HIGH)
    GPIO.output(motor4_7, GPIO.LOW)
    GPIO.output(motor4_8, GPIO.HIGH) 

# El carro avanza hacia atras
def avanzar_hacia_atras():
    GPIO.output(motor1_1, GPIO.LOW)
    GPIO.output(motor1_2, GPIO.HIGH)
    GPIO.output(motor2_3, GPIO.LOW)
    GPIO.output(motor2_4, GPIO.HIGH)
    GPIO.output(motor3_5, GPIO.HIGH)
    GPIO.output(motor3_6, GPIO.LOW)  
    GPIO.output(motor4_7, GPIO.HIGH)
    GPIO.output(motor4_8, GPIO.LOW)   

# El carro gira hacia la izquierda
def girar_hacia_izquierda():
    GPIO.output(motor2_3, GPIO.HIGH)
    GPIO.output(motor2_4, GPIO.LOW)
    GPIO.output(motor3_5, GPIO.LOW)
    GPIO.output(motor3_6, GPIO.HIGH)

# El carro gira hacia la derecha
def girar_hacia_derecha():
    GPIO.output(motor1_1, GPIO.HIGH)
    GPIO.output(motor1_2, GPIO.LOW)
    GPIO.output(motor4_7, GPIO.LOW)
    GPIO.output(motor4_8, GPIO.HIGH) 

# Detener el carro
def detener_carro():
    GPIO.output(motor1_1, GPIO.LOW)
    GPIO.output(motor1_2, GPIO.LOW)
    GPIO.output(motor2_3, GPIO.LOW)
    GPIO.output(motor2_4, GPIO.LOW)
    GPIO.output(motor3_5, GPIO.LOW)
    GPIO.output(motor3_6, GPIO.LOW)
    GPIO.output(motor4_7, GPIO.LOW)
    GPIO.output(motor4_8, GPIO.LOW)


def obtener_distancia():
    # Enviar un pulso inicial al pin Trigger del sensor
    GPIO.output(GPIO_TRIGGER, True)
    time.sleep(0.00001)
    GPIO.output(GPIO_TRIGGER, False)

    # Registrar el tiempo de inicio y finalización del pulso de eco
    inicio_tiempo = time.time()
    fin_tiempo = time.time()

    while GPIO.input(GPIO_ECHO) == 0:
        inicio_tiempo = time.time()

    while GPIO.input(GPIO_ECHO) == 1:
        fin_tiempo = time.time()

    # Calcular la duración del pulso de eco
    duracion = fin_tiempo - inicio_tiempo

    # Calcular la distancia en centímetros (velocidad del sonido: 34300 cm/s)
    distancia = (duracion * 34300) / 2

    return distancia



# bucle principal
try:
    while True:
        #girar_hacia_izquierda()  # Por ejemplo, girar a la izquierda
        #time.sleep(2)  # Mantener la dirección durante 1 segundo
        avanzar_hacia_adelante()  # Avanzar si no hay obstáculos
        time.sleep(1)  # Mantener la dirección durante 1 segundo
        detener_carro()
        time.sleep(3)  # Mantener la dirección durante 1 segundo

        
except KeyboardInterrupt:
    # Limpiar los recursos GPIO al salir
    GPIO.cleanup()




