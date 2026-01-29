# Se extraen las caracteristicas del rostro y se representan a través de un vector, 
# este vector es comparado con el vector obtenido con el rostro visto en la cámara, 
# si ambos coinciden se obtiene "True", de lo contrario "false".

# importar librerias
import cv2
import face_recognition

# Procesamiento de Imagen base para la comparación

# Leer imagen de referencia que se utilizará para reconocer el rostro
image = cv2.imread("foto_2.jpg")

# Detectar ubicación del rostro en la imagen (devuelve las coordenadas del rectángulo) 
face_loc = face_recognition.face_locations(image)[0]

# Obtener codificaciones faciales (vector numérico de 128 elementos que representa características del rostro)
face_image_encodings = face_recognition.face_encodings(image, known_face_locations=[face_loc])[0]

# Imprimir el vector de características de la imagen de referencia
print("Vector de la foto:", face_image_encodings)

# Procesamiento de video en tiempo real

# Iniciar captura de video desde la cámara
cap = cv2.VideoCapture(0, cv2.CAP_DSHOW)

while True:
     # Leer un frame de la cámara
     ret, frame = cap.read()
     if ret == False: break # Si no se puede leer el frame, salir del bucle

     # Voltear el frame horizontalmente (efecto espejo)
     frame = cv2.flip(frame, 1)

     # Detectar ubicaciones de rostros en el frame (utilizando el modelo 'cnn')
     face_locations = face_recognition.face_locations(frame, model="cnn")

     # Si se detecta al menos un rostro
     if face_locations != []:
          for face_location in face_locations:
               # Obtener codificación facial del rostro detectado
               face_frame_encodings = face_recognition.face_encodings(frame, known_face_locations=[face_location])[0]

               # Comparar el rostro del frame con la imagen base
               result = face_recognition.compare_faces([face_image_encodings], face_frame_encodings)

               print("Video:", face_frame_encodings)

               # Dependiendo del resultado, asignar etiqueta y color
               if result[0] == True:
                    text = "Miguel"          # Si se reconoce el rostro
                    color = (125, 220, 0)    # Verde
               else:
                    text = "Desconocido"     # Si no se reconoce
                    color = (50, 50, 255)    # Rojo

               # Dibujar rectángulo para nombre
               cv2.rectangle(frame, (face_location[3], face_location[2]), (face_location[1], face_location[2] + 30), color, -1)

               # Dibujar rectángulo alrededor del rostro
               cv2.rectangle(frame, (face_location[3], face_location[0]), (face_location[1], face_location[2]), color, 2)

               # Crear cuadro para "Desconocido"
               cv2.putText(frame, text, (face_location[3], face_location[2] + 20), 2, 0.7, (255, 255, 255), 1)

     # Mostrar el frame procesado
     cv2.imshow("Frame", frame)

     # Leer la tecla presionada
     k = cv2.waitKey(1)
     if k == 27 & 0xFF: # Si se presiona 'ESC', salir del bucle
          break

# Liberar la cámara y cerrar todas las ventanas
cap.release()
cv2.destroyAllWindows()

