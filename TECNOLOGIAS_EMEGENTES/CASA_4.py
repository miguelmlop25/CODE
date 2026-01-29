# RECONOCIMIENTO FACIAL + VOZ + SERVOS
import cv2
import face_recognition
import speech_recognition as sr
from gpiozero import AngularServo, LED
from time import sleep
# -------------------------------
# Procesamiento de Imagen base
# -------------------------------
image = cv2.imread("foto_2.jpg")
face_loc = face_recognition.face_locations(image)[0]
face_image_encodings = face_recognition.face_encodings(image, known_face_locations=[face_loc])[0]
print("Vector de rostro cargado")
# -------------------------------
# Configuración de Servos y LEDs
# -------------------------------
servo_M = AngularServo(17, min_angle=-90, max_angle=90,
                       min_pulse_width=0.5/1000, max_pulse_width=2.3/1000,
                       initial_angle=None)

servo_L = AngularServo(18, min_angle=-90, max_angle=90,
                       min_pulse_width=0.5/1000, max_pulse_width=2.3/1000,
                       initial_angle=None)
led_M = LED(9)   # LED asociado a servo_M
led_L = LED(25)  # LED asociado a servo_L
# -------------------------------
# Funciones auxiliares
# -------------------------------
def mover_servo_M():
    print("🔓 Abriendo CASA")
    led_M.on()
    servo_M.angle = 80
    sleep(4)
    servo_M.angle = -40
    sleep(0.5)
    led_M.off()
def mover_servo_L():
    print("🔓 Abriendo GARAJE")
    led_L.on()
    servo_L.angle = 80
    sleep(4)
    servo_L.angle = -40
    sleep(0.5)
    led_L.off()
def escuchar_comando():
    """Escucha el micrófono y devuelve el texto reconocido en minúsculas"""
    r = sr.Recognizer()
    with sr.Microphone() as source:
        print("🎤 Esperando comando de voz...")
        r.adjust_for_ambient_noise(source, duration=1)  # filtra ruido ambiente
        audio = r.listen(source, phrase_time_limit=5)
    try:
        comando = r.recognize_google(audio, language="es-ES")
        print("👂 Comando detectado:", comando)
        return comando.lower()
    except sr.UnknownValueError:
        print("⚠️ No se entendió el comando")
    except sr.RequestError:
        print("⚠️ Error con el servicio de reconocimiento")
    return None
# -------------------------------
# Captura de video en tiempo real
# -------------------------------
cap = cv2.VideoCapture(0)
while True:
    ret, frame = cap.read()
    if not ret:
        break
    frame = cv2.flip(frame, 1)
    face_locations = face_recognition.face_locations(frame, model="cnn")
    if face_locations != []:
        for face_location in face_locations:
            face_frame_encodings = face_recognition.face_encodings(frame, known_face_locations=[face_location])[0]
            result = face_recognition.compare_faces([face_image_encodings], face_frame_encodings)
            if result[0] == True:
                text = "Miguel"
                color = (125, 220, 0)
                # ---------------------------
                # Reconocido → esperar comando
                # ---------------------------
                comando = escuchar_comando()
                if comando:
                    if "abrir casa" in comando:
                        mover_servo_M()
                    elif "abrir garaje" in comando:
                        mover_servo_L()
                    else:
                        print("Comando no válido")
            else:
                text = "Desconocido"
                color = (50, 50, 255)
            # Dibujar rectángulos en el frame
            cv2.rectangle(frame, (face_location[3], face_location[2]),
                          (face_location[1], face_location[0]), color, 2)
            cv2.rectangle(frame, (face_location[3], face_location[2]),
                          (face_location[1], face_location[2] + 30), color, -1)
            cv2.putText(frame, text, (face_location[3], face_location[2] + 20),
                        2, 0.7, (255, 255, 255), 1)
    cv2.imshow("Frame", frame)
    k = cv2.waitKey(1)
    if k == 27 & 0xFF:  # ESC para salir
        break
cap.release()
cv2.destroyAllWindows()
servo_M.angle = None
servo_L.angle = None
led_M.off()
led_L.off()
