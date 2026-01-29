from gpiozero import AngularServo
from time import sleep

# Inicialización de los servos
servo_1 = AngularServo(18, min_pulse_width=0.0006, max_pulse_width=0.0023)

while True:
    # Movimientos del servo 1
    servo_1.angle = 10
    sleep(2)
    servo_1.angle = 0
    sleep(2)
    servo_1.angle = -5
    sleep(2)
    
