import RPi.GPIO as GPIO
import time

# Configurar los pines GPIO
GPIO.setmode(GPIO.BCM)
GPIO.setwarnings(False)
GPIO_TRIGGER = 18
GPIO_ECHO = 17
GPIO.setup(GPIO_TRIGGER, GPIO.OUT)
GPIO.setup(GPIO_ECHO, GPIO.IN)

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

if __name__ == '__main__':
    try:
        while True:
            distancia = obtener_distancia()
            print("Distancia: %.2f cm" % distancia)
            time.sleep(1)

    except KeyboardInterrupt:
        GPIO.cleanup()