from gpiozero import AngularServo
from time import sleep

#--------------Para la garra esta configuracon (Listo)-------------------
#Mantener garra cerrada al inicio si no puede fallar 
servo = AngularServo(24, min_pulse_width=0.0006, max_pulse_width=0.0023)
altura2 = AngularServo(2, min_pulse_width=0.0006, max_pulse_width=0.0023)
while (True):
    servo.angle = 30 #Abrir garra en 2 segundos
    sleep(2)
    altura2.angle = 60 #Estirar brazo
    sleep(2)
    servo.angle = -30 #Cerrar garra en 6 segundos
    sleep(2)
    altura2.angle = 30 #Estirar brazo
    sleep(2)
    break
    

#---------------Para que gire (falta)----------------------------   
base = AngularServo(18, min_pulse_width=0.0006, max_pulse_width=0.0023) 
while (True):
    base.angle = 0 # Gira para la izquierda
    sleep(2)
    #base.angle = -10 
    #sleep(6)
    break