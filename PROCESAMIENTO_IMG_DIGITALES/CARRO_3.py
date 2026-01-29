# librerias importadas para controlar los pines de 
# la raspberry y para la deteccion de color
import cv2 
import numpy as np
import RPi.GPIO as GPIO
import time
from gpiozero import AngularServo

# iniciar captura de video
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

# Configuracion de los pines del sensor ultrasÃ³nico, uno de entrada y uno de salida
GPIO.setup(GPIO_ECHO, GPIO.IN)
GPIO.setup(GPIO_TRIGGER, GPIO.OUT)

# MOVIMIENTOS DEL CARRO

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

# El carro gira hacia la izquierda
def girar_hacia_izquierda():
    GPIO.output(motor2_3, GPIO.HIGH)
    GPIO.output(motor2_4, GPIO.LOW)
    GPIO.output(motor3_5, GPIO.LOW)
    GPIO.output(motor3_6, GPIO.HIGH)
    time.sleep(0.8)
    detener_carro()
    time.sleep(1)

# El carro gira hacia la derecha
def girar_hacia_derecha():
    GPIO.output(motor1_1, GPIO.HIGH)
    GPIO.output(motor1_2, GPIO.LOW)
    GPIO.output(motor4_7, GPIO.LOW)
    GPIO.output(motor4_8, GPIO.HIGH) 
    time.sleep(0.8)
    detener_carro()
    time.sleep(1)

# El carro gira 180 grados
def girar_180():
    GPIO.output(motor1_1, GPIO.HIGH)
    GPIO.output(motor1_2, GPIO.LOW)
    GPIO.output(motor4_7, GPIO.LOW)
    GPIO.output(motor4_8, GPIO.HIGH) 
    time.sleep(1.35)
    detener_carro()
    time.sleep(1)

# Si detecta un color acercar el carro y detenerse enfrente
def color_detectado_acercar_carro():
    distancia = obtener_distancia()
    avanzar_hacia_adelante()
    if distancia < 20:
        detener_carro()
        time.sleep(15)
        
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

# BUCLE PRINCIPAL, ENCARGADO DE REALIZAR LA DETECCON DE COLOR
# Y DE MOVER EL CARRO DE ACUERDO CON LA DISTANCIA QUE SEA OBTENIDA

try:
    while True:
        ###
        ret, frame = cap.read()
        if not ret:
            break

        hsv_frame = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)

        # Rango de color azul
        azul_bajo = np.array([90, 100, 100])
        azul_alto = np.array([130, 255, 255])

        # Mascara azul
        mascara_azul = cv2.inRange(hsv_frame, azul_bajo, azul_alto)

        # Deteccion de contornos
        contornos, _ = cv2.findContours(mascara_azul, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)

        figura_detectada = False

        for contorno in contornos:
            # Contorno
            aprox = cv2.approxPolyDP(contorno, 0.03 * cv2.arcLength(contorno, True), True)

            # Deteccion de figura triangular
            if len(aprox) == 3:
                cv2.drawContours(frame, [aprox], 0, (0, 255, 0), 2)
                cv2.putText(frame, 'Triangulo', (aprox[0][0][0], aprox[0][0][1]), cv2.FONT_HERSHEY_SIMPLEX, 0.5, (0, 255, 0), 2, cv2.LINE_AA)
                figura_detectada = True

        ##
        # Deteccion de color azul y figura triangular

        if np.sum(mascara_azul) > 0 and figura_detectada:
            print('Triangulo Azul detectado')
            color_detectado_acercar_carro()
        else:
            print('Ninguna figura triangular azul detectada')
        #####
    
        # DETECCIoN DE OBSTACULOS

        # Obtener distancia
        distancia = obtener_distancia()
        print("Distancia: %.2f cm" % distancia)

        # Si hay un obstÃ¡culo cerca, cambiar de direcciÃ³n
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
                # Si (ver_derecha y ver_izquierda) son < 30 ir hacia atras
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

    #cap.release()
    #cv2.destroyAllWindows()

except KeyboardInterrupt:
    # Limpiar recursos GPIO al salir
    GPIO.cleanup()



        






