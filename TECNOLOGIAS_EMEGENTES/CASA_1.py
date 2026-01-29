# MOVIMIENTO DE SERVOS
from gpiozero import AngularServo, LED
from time import sleep

# Configuraciï¿½n de los servos (arrancan en reposo: angle=None)
servo_M = AngularServo(17, min_angle=-90, max_angle=90,
                       min_pulse_width=0.5/1000, max_pulse_width=2.3/1000,
                       initial_angle=None)

servo_L = AngularServo(18, min_angle=-90, max_angle=90,
                       min_pulse_width=0.5/1000, max_pulse_width=2.3/1000,
                       initial_angle=None)

# Configuraciï¿½n de los LEDs
led_M = LED(9)   # LED asociado al servo en GPIO17
led_L = LED(25)  # LED asociado al servo en GPIO18

print("Escribe 'M' para mover el servo en GPIO17 y encender LED en GPIO9")
print("Escribe 'L' para mover el servo en GPIO18 y encender LED en GPIO25")
print("Escribe 'Q' para salir")

while True:
    comando = input("Ingresa comando (M/L/Q): ").strip().upper()

    if comando == "M":
        print("Moviendo servo en GPIO17 ? LED GPIO9 ENCENDIDO")
        led_M.on()           # Enciende el LED
        servo_M.angle = 80   # Mueve 20ï¿½ a la derecha
        sleep(4)             # Espera 4 segundos
        servo_M.angle = -40  # Mueve a -20ï¿½ (izquierda)
        sleep(0.5)
        led_M.off()          # Apaga el LED despuï¿½s del movimiento

    elif comando == "L":
        print("Moviendo servo en GPIO18 ? LED GPIO25 ENCENDIDO")
        led_L.on()           # Enciende el LED
        servo_L.angle = 80   # Mueve 20ï¿½ a la derecha
        sleep(4)             # Espera 4 segundos
        servo_L.angle = -40  # Mueve a -20ï¿½ (izquierda)
        sleep(0.5)
        led_L.off()          # Apaga el LED despuï¿½s del movimiento

    elif comando == "Q":
        print("Saliendo del programa...")
        servo_M.angle = None
        servo_L.angle = None
        led_M.off()
        led_L.off()
        break

    else:
        print("Comando no reconocido. Usa M, L o Q.")

