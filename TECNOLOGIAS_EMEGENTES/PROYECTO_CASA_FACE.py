
# =======================================
# RECONOCIMIENTO FACIAL + VOZ + SERVOS + LEDS DE ESTADO
# =======================================
import cv2
import face_recognition
import speech_recognition as sr
from gpiozero import AngularServo, LED
from time import sleep

# -------------------------------
# Procesamiento de Imagen base
# -------------------------------
image = cv2.imread("foto.jpg")
face_loc = face_recognition.face_locations(image)[0]
face_image_encodings = face_recognition.face_encodings(image, known_face_locations=[face_loc])[0]
print("âœ… Vector de rostro cargado")

# -------------------------------
# ConfiguraciÃ³n de Servos y LEDs
# -------------------------------
servo_M = AngularServo(17, min_angle=-90, max_angle=90,
                       min_pulse_width=0.5/1000, max_pulse_width=2.3/1000,
                       initial_angle=None)

servo_L = AngularServo(18, min_angle=-90, max_angle=90,
                       min_pulse_width=0.5/1000, max_pulse_width=2.3/1000,
                       initial_angle=None)

led_M = LED(9)    # LED asociado a servo_M
led_L = LED(25)   # LED asociado a servo_L
led_desconocido = LED(26)  # LED de rostro NO reconocido
led_reconocido  = LED(20)  # LED de rostro reconocido

# -------------------------------
# Funciones auxiliares
# -------------------------------
def mover_servo_M():
    print("ðŸ”“ Abriendo CASA")
    led_M.off()
    servo_M.angle = 80
    sleep(4)
    servo_M.angle = -40
    sleep(0.5)
    led_M.off()
    sleep(15)

def mover_servo_L():
    print("ðŸ”“ Abriendo GARAJE")
    led_L.off()
    servo_L.angle = 80
    sleep(4)
    servo_L.angle = -40
    sleep(0.5)
    led_L.off()
    sleep(15)

def escuchar_comando():
    """Escucha el micrÃ³fono y devuelve el texto reconocido en minÃºsculas"""
    r = sr.Recognizer()
    with sr.Microphone() as source:
        print("ðŸŽ¤ Esperando comando de voz...")
        r.adjust_for_ambient_noise(source, duration=1)  # filtra ruido ambiente
        audio = r.listen(source, phrase_time_limit=5)

    try:
        comando = r.recognize_google(audio, language="es-ES")
        print("ðŸ‘‚ Comando detectado:", comando)
        return comando.lower()
    except sr.UnknownValueError:
        print("âš ï¸ No se entendiÃ³ el comando")
    except sr.RequestError:
        print("âš ï¸ Error con el servicio de reconocimiento")
    return None

# -------------------------------
# Captura de video en tiempo real
# -------------------------------
cap = cv2.VideoCapture(0)

while True:
    led_M.on()
    led_L.on()
    led_reconocido.on()

    ret, frame = cap.read()
    if not ret:
        break

    frame = cv2.flip(frame, 1)
    face_locations = face_recognition.face_locations(frame, model="hog")

    if face_locations != []:
        for face_location in face_locations:
            face_frame_encodings = face_recognition.face_encodings(frame, known_face_locations=[face_location])[0]
            result = face_recognition.compare_faces([face_image_encodings], face_frame_encodings)

            if result[0] == True:
                text = "Miguel"
                color = (125, 220, 0)

                # Encender LED de rostro reconocido
                led_reconocido.off()
                led_desconocido.on()

                # ---------------------------
                # Reconocido â†’ esperar comando
                # ---------------------------
                comando = escuchar_comando()
                if comando:
                    if "abrir casa" in comando:
                        mover_servo_M()
                    elif "abrir garaje" in comando:
                        mover_servo_L()
                    else:
                        print("âš ï¸ Comando no vÃ¡lido")
            else:
                text = "Desconocido"
                color = (50, 50, 255)

                # Encender LED de rostro NO reconocido
                led_desconocido.off()
                led_reconocido.on()

            # Dibujar rectÃ¡ngulos en el frame
            cv2.rectangle(frame, (face_location[3], face_location[2]),
                          (face_location[1], face_location[0]), color, 2)
            cv2.rectangle(frame, (face_location[3], face_location[2]),
                          (face_location[1], face_location[2] + 30), color, -1)
            cv2.putText(frame, text, (face_location[3], face_location[2] + 20),
                        2, 0.7, (255, 255, 255), 1)
    else:
        # Si no hay rostros, apagar ambos LEDs de estado
        led_desconocido.on()
        led_reconocido.on()

    cv2.imshow("Frame", frame)

    k = cv2.waitKey(1)
    if k == 27 & 0xFF:  # ESC para salir
        break

# -------------------------------
# Limpieza final
# -------------------------------
cap.release()
cv2.destroyAllWindows()
servo_M.angle = None
servo_L.angle = None
led_M.on()
led_L.on()
led_desconocido.on()
led_reconocido.on()