# CODIGO DE PROYECTO

# Librerias importadas para controlar los pines de 
# la raspberry y para la deteccion de color
import cv2 
import numpy as np
import RPi.GPIO as GPIO
import time
from gpiozero import AngularServo

# Iniciar captura de video
cap = cv2.VideoCapture(0)

# Configuracion del modo de los pines
GPIO.setmode(GPIO.BCM)
# No mostrar las advertencias de la librerias
GPIO.setwarnings(False)

# CONFIGURACION DE LOS PINES DE LA RASPBERRY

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

# Pin para controlar el servomotor
servomotor = AngularServo(24, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 

# Pines para controlar el sensor ultrasonico
GPIO_ECHO = 17
GPIO_TRIGGER = 18

# Configuracion de los pines del primer, segundo, tercer y cuarto motor como salidas
GPIO.setup(motor1_1, GPIO.OUT)
GPIO.setup(motor1_2, GPIO.OUT)
GPIO.setup(motor2_3, GPIO.OUT)
GPIO.setup(motor2_4, GPIO.OUT)
GPIO.setup(motor3_5, GPIO.OUT)
GPIO.setup(motor3_6, GPIO.OUT)
GPIO.setup(motor4_7, GPIO.OUT)
GPIO.setup(motor4_8, GPIO.OUT)

# Configuracion de los pines del sensor ultrasonico, uno de entrada y uno de salida
GPIO.setup(GPIO_ECHO, GPIO.IN)
GPIO.setup(GPIO_TRIGGER, GPIO.OUT)

# AJUSTE DE LA VELOCIDAD DE LOS MOTORES

# Configuracion de PWM para los motores
pwm_frequencia = 1000 # frecuencia en Hz
velocidad = 70  # Ciclo de trabajo al 70%

# Configuracion de PWM en los pines de los motores
pwm_motor1_1 = GPIO.PWM(motor1_1, pwm_frequencia)
pwm_motor1_2 = GPIO.PWM(motor1_2, pwm_frequencia)
pwm_motor2_3 = GPIO.PWM(motor2_3, pwm_frequencia)
pwm_motor2_4 = GPIO.PWM(motor2_4, pwm_frequencia)
pwm_motor3_5 = GPIO.PWM(motor3_5, pwm_frequencia)
pwm_motor3_6 = GPIO.PWM(motor3_6, pwm_frequencia)
pwm_motor4_7 = GPIO.PWM(motor4_7, pwm_frequencia)
pwm_motor4_8 = GPIO.PWM(motor4_8, pwm_frequencia)

# Inicializacion de PWM con ciclo de trabajo 0
pwm_motor1_1.start(0)
pwm_motor1_2.start(0)
pwm_motor2_3.start(0)
pwm_motor2_4.start(0)
pwm_motor3_5.start(0)
pwm_motor3_6.start(0)
pwm_motor4_7.start(0)
pwm_motor4_8.start(0)

# MOVIMIENTOS DEL CARRO

# El carro avanza hacia adelante
def avanzar_hacia_adelante():
    pwm_motor1_1.ChangeDutyCycle(velocidad)
    pwm_motor1_2.ChangeDutyCycle(0)
    pwm_motor2_3.ChangeDutyCycle(velocidad)
    pwm_motor2_4.ChangeDutyCycle(0)
    pwm_motor3_5.ChangeDutyCycle(0)
    pwm_motor3_6.ChangeDutyCycle(velocidad)
    pwm_motor4_7.ChangeDutyCycle(0)
    pwm_motor4_8.ChangeDutyCycle(velocidad)

# El carro avanza hacia atras
def avanzar_hacia_atras():
    pwm_motor1_1.ChangeDutyCycle(0)
    pwm_motor1_2.ChangeDutyCycle(velocidad)
    pwm_motor2_3.ChangeDutyCycle(0)
    pwm_motor2_4.ChangeDutyCycle(velocidad)
    pwm_motor3_5.ChangeDutyCycle(velocidad)
    pwm_motor3_6.ChangeDutyCycle(0)
    pwm_motor4_7.ChangeDutyCycle(velocidad)
    pwm_motor4_8.ChangeDutyCycle(0)  

# Detener el carro
def detener_carro():
    pwm_motor1_1.ChangeDutyCycle(0)
    pwm_motor1_2.ChangeDutyCycle(0)
    pwm_motor2_3.ChangeDutyCycle(0)
    pwm_motor2_4.ChangeDutyCycle(0)
    pwm_motor3_5.ChangeDutyCycle(0)
    pwm_motor3_6.ChangeDutyCycle(0)
    pwm_motor4_7.ChangeDutyCycle(0)
    pwm_motor4_8.ChangeDutyCycle(0)

# El carro gira hacia la izquierda
def girar_hacia_izquierda():
    pwm_motor2_3.ChangeDutyCycle(velocidad)
    pwm_motor2_4.ChangeDutyCycle(0)
    pwm_motor3_5.ChangeDutyCycle(0)
    pwm_motor3_6.ChangeDutyCycle(velocidad)
    time.sleep(1.25)
    detener_carro()
    time.sleep(1)
 
# El carro gira hacia la derecha
def girar_hacia_derecha():
    pwm_motor1_1.ChangeDutyCycle(velocidad)
    pwm_motor1_2.ChangeDutyCycle(0)
    pwm_motor4_7.ChangeDutyCycle(0)
    pwm_motor4_8.ChangeDutyCycle(velocidad)
    time.sleep(1.25)
    detener_carro()
    time.sleep(1)

# El carro gira 180 grados
def girar_180():
    pwm_motor1_1.ChangeDutyCycle(velocidad)
    pwm_motor1_2.ChangeDutyCycle(0)
    pwm_motor4_7.ChangeDutyCycle(0)
    pwm_motor4_8.ChangeDutyCycle(velocidad)
    time.sleep(2.35)
    detener_carro()
    time.sleep(1)

# Si detecta el color acercar el carro y detenerse enfrente
def color_detectado_detenerse():
    detener_carro()
    time.sleep(28)
        
# OBTENER LA DISTANCIA MEDIANTE EL SENSOR ULTRASONICO

# Obtener distancia en cm
def obtener_distancia():
    # Enviar un pulso inicial al pin Trigger del sensor
    GPIO.output(GPIO_TRIGGER, True)
    time.sleep(0.00001)
    GPIO.output(GPIO_TRIGGER, False)
    # Registrar el tiempo de inicio y finalizaciÃ³n del pulso de eco
    inicio_tiempo = time.time()
    fin_tiempo = time.time()
    while GPIO.input(GPIO_ECHO) == 0:
        inicio_tiempo = time.time()
    while GPIO.input(GPIO_ECHO) == 1:
        fin_tiempo = time.time()
    # Calcular la duraciÃ³n del pulso de eco
    duracion = fin_tiempo - inicio_tiempo
    # Calcular la distancia en centÃ­metros (velocidad del sonido: 34300 cm/s)
    distancia = (duracion * 34300) / 2
    return distancia

# Obtener la distancia de la izquierda
def distancia_izquierda():
    # Mover el servo para apuntar el sensor ultrasonico hacia la izquierda
    servomotor.angle = 90
    # Esperar a que el servo se mueva
    time.sleep(1)  
    # Obtener la distancia en la direcciÃ³n izquierda
    distancia = obtener_distancia()
    # Mover el servo hacia enfrente
    servomotor.angle = 0
    return distancia

# Obtener la distancia de la derecha
def distancia_derecha():
    # Mover el servo para apuntar el sensor ultrasonico hacia la derecha
    servomotor.angle = -90
    # Esperar a que el servo se mueva
    time.sleep(1)  
    # Obtener la distancia en la direcciÃ³n derecha
    distancia = obtener_distancia()
    # Mover el servo hacia enfrente
    servomotor.angle = 0
    return distancia

# BUCLE PRINCIPAL, ENCARGADO DE REALIZAR LA DETECCION DE COLOR
# Y DE MOVER EL CARRO DE ACUERDO CON LA DISTANCIA QUE SEA OBTENIDA

try:
    while True:
        # DETECCION DE COLOR

        # Inicia video
        # Capturar fotograma por fotograma
        ret, frame = cap.read()
    
        if not ret:
            break
    
        # Convertir el fotograma a espacio de color HSV
        hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    
        # Definir los rangos de color para el rojo en HSV
        lower_red = np.array([0, 100, 100])
        upper_red = np.array([10, 255, 255])
    
        # Filtrar el color rojo en el fotograma
        mask = cv2.inRange(hsv_frame, lower_red, upper_red)
    
        # Aplicar desenfoque para eliminar el ruido
        blur_mask = cv2.medianBlur(mask, 5)
    
        # Detectar circulos usando la transformada de Hough
        circles = cv2.HoughCircles(blur_mask, cv2.HOUGH_GRADIENT, dp=1, minDist=50,
                               param1=50, param2=30, minRadius=5, maxRadius=1000)
    
        # Verificacion del circulo de color rojo
        circulo_rojo_detectado = False
    
        # Verificar si se detectaron circulos
        if circles is not None:
            # Convertir los parametros a enteros
            circles = np.round(circles[0, :]).astype("int")
        
            # Obtener dimension de la mascara
            mask_altura, mask_ancho = mask.shape
        
            # Dibujar los circulos detectados
            for (x, y, r) in circles:
                # Verificar si el centro del circulo esta dentro de los limites de la mascara
                if 0 <= x < mask_ancho and 0 <= y < mask_altura:
                    # Verificar si el centro del circulo es rojo
                    if mask[y, x] == 255:
                        cv2.circle(frame, (x, y), r, (0, 255, 0), 2)  # Dibujar el circulo
                        cv2.circle(frame, (x, y), 2, (0, 0, 255), 3)  # Dibujar el centro del circulo
                        circulo_rojo_detectado = True
    
        # Imprimir el mensaje correspondiente
        if circulo_rojo_detectado:
            print("Circulo de color rojo detectado")
            color_detectado_detenerse()

        else:
            print("Ningun circulo de color rojo detectado")
    
    
        # DETECCION DE OBSTACULOS

        # Obtener distancia
        distancia = obtener_distancia()
        print("Distancia: %.2f cm" % distancia)

        # Si hay un obstaculo cerca, cambiar de direccion
        if distancia < 30:
            detener_carro()

            # Deteccion de osbtaculos en la derecha
            ver_derecha = distancia_derecha()

            time.sleep(2)

            # Deteccion de obstaculos en la izquierda  
            ver_izquierda = distancia_izquierda()

            if ver_izquierda > ver_derecha:
                print("Obstaculo detectado, girando hacia la izquierda")
                # Girar hacia la izquierda
                girar_hacia_izquierda()

            elif ver_derecha > ver_izquierda:
                print("Obstaculo detectado, girando hacia la derecha")
                # Girar hacia la derecha
                girar_hacia_derecha()  

            else: 
                # Si (ver_derecha y ver_izquierda) son < 30, ir hacia atras
               print("Osbtaculos detectados, regresando hacia atras")
               avanzar_hacia_atras()
               time.sleep(1.5)
               detener_carro()
               time.sleep(1.5)
               girar_180()

        else:
            # Avanzar si no hay obstaculos
            print("Avanzando hacia adelante")
            avanzar_hacia_adelante()
            time.sleep(0.1)

        cv2.imshow("Circulos detectados", frame)

    #cap.release()
    #cv2.destroyAllWindows()

except KeyboardInterrupt:
    # Limpiar recursos GPIO
    GPIO.cleanup()
    
       