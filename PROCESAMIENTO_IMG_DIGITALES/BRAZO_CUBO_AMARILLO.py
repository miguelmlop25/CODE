from gpiozero import AngularServo
from time import sleep 

# PARTE DE ABAJO DEL BRAZO
P_servo_1 = AngularServo(9, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 
# MOVIMIENTO DE LA GARRA
P_servo_2 = AngularServo(11, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 
# BRAZO SERVO DE LA DERECHA 
P_servo_3 = AngularServo(8, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 
# BRAZO SERVO DE LA IZQUIERDA
P_servo_4 = AngularServo(7, min_pulse_width=0.5/1000, max_pulse_width=2.3/1000) 

def mover_servo_lentamente(servo, angulo_inicial, angulo_final, pasos, duracion):
    angle_delta = (angulo_final - angulo_inicial) / pasos
    for _ in range(pasos):
        angulo_inicial += angle_delta
        servo.angle = angulo_inicial
        sleep(duracion / pasos)

while True:
    print("Color detectado: AMARILLO")
    # Movimientos del brazo para colocarlo en la posición inicial
    P_servo_1.angle = 90 # gira el brazo frente al cubo
    sleep(2)
    P_servo_3.angle = -70 # Sube el brazo, servo derecho
    sleep(2)
    P_servo_2.angle = -40 # Abre la garra
    sleep(2) 
    P_servo_4.angle = -55 # Baja el brazo, servo izquierdo
    sleep(2)   
    # Fin del movimiento inicial
  
    # Movimientos para recojer un cubo de color AMARILLO y llevarlo a su caja
    P_servo_3.angle = -8 # Baja el brazo para recojer el cubo
    sleep(2)   
    P_servo_2.angle = 10 # Cierra la garra y recoje el cubo
    sleep(2)   
    P_servo_3.angle = -50 # Sube el brazo, servo derecho
    sleep(2)   
    P_servo_4.angle = 5 # Sube el brazo, servo izquierdo
    sleep(2)   
    mover_servo_lentamente(P_servo_1, 90, -35, 20, 20)  # Gira el brazo hacia la caja amarilla
    sleep(2)
    P_servo_4.angle = -25 # Baja el brazo, servo izquierdo
    sleep(2)
    P_servo_3.angle = -30 # Estira el brazo para alcanzar la caja, servo derecho
    sleep(2)
    P_servo_2.angle = -40 # Abre la garra y suelta el cubo en su caja
    sleep(2)
    P_servo_4.angle = 5 # Levanta el brazo, servo izquierdo
    sleep(2)
    P_servo_3.angle = -50 # Sube el brazo, servo derecho
    sleep(5)
