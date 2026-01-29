import RPi.GPIO as GPIO
import time

# Definir los pines
TRIG_PIN = 18
ECHO_PIN = 17

def setup():
    # Configurar los pines de la Raspberry Pi
    GPIO.setmode(GPIO.BCM)
    GPIO.setup(TRIG_PIN, GPIO.OUT)
    GPIO.setup(ECHO_PIN, GPIO.IN)

def get_distance():
    # Limpiar el pin TRIG
    GPIO.output(TRIG_PIN, False)
    time.sleep(0.1)

    # Enviar un pulso de 10us al pin TRIG
    GPIO.output(TRIG_PIN, True)
    time.sleep(0.00001)
    GPIO.output(TRIG_PIN, False)

    # Esperar hasta que el pin ECHO se active
    while GPIO.input(ECHO_PIN) == 0:
        pulse_start = time.time()

    # Esperar hasta que el pin ECHO se desactive
    while GPIO.input(ECHO_PIN) == 1:
        pulse_end = time.time()

    # Calcular la duración del pulso
    pulse_duration = pulse_end - pulse_start

    # Calcular la distancia (velocidad del sonido * tiempo / 2)
    speed_of_sound = 34300  # Velocidad del sonido en cm/s
    distance = (speed_of_sound * pulse_duration) / 2

    return distance

def cleanup():
    GPIO.cleanup()

if __name__ == '__main__':
    try:
        setup()
        while True:
            dist = get_distance()
            print("Distancia: %.2f cm" % dist)
            time.sleep(1)
    except KeyboardInterrupt:
        print("Interrupción del usuario")
    finally:
        cleanup()

