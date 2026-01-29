from gpiozero import AngularServo
from time import sleep 

servo180 = AngularServo(18, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000)

for i in range(-35, 125, 5):
    print(i)
    servo180.angle=i
    sleep(1)
servo180.angle=0


while True:
    # Movimientos del servo 1
    servo180.angle = -35
    sleep(2)
    s
    servo180.angle = 135
