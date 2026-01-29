#!/usr/bin/env python3
"""
Autentica con huella_buena.png y, si coincide, descifra mensaje.enc.
Imprime el texto o deniega el acceso.
"""

# ——— IMPORTACIÓN DE LIBRERÍAS NECESARIAS ———
import os
import cv2                          # OpenCV para procesar imágenes
import numpy as np                  # NumPy para operaciones numéricas
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.kdf.pbkdf2 import PBKDF2HMAC
from cryptography.fernet import Fernet, InvalidToken  # Para cifrado y manejo de tokens
import base64                       # Para codificación segura

# —————————————————————————————
# CONFIGURACIÓN DE ARCHIVOS Y RUTAS
BASE_DIR      = r"C:\Users\migue\Downloads"   # Directorio base donde están los archivos
HUELLA_FN     = "huella_buena.png"            # Imagen de huella esperada para autenticar
INPUT_TOKEN   = "mensaje.enc"                 # Archivo cifrado que se intentará descifrar
# —————————————————————————————

# ——— PARÁMETROS DE SEGURIDAD Y UMBRAL ———
SALT           = b"mi_salt_fija_1234"         # Salt fijo usado para derivación de clave
ITERATIONS     = 100_000                      # Iteraciones del algoritmo KDF PBKDF2
EDGE_THRESHOLD = 1000                         # Umbral mínimo de bordes detectados para validar huella

# —————————————————————————————
# FUNCIÓN PARA VALIDAR SI UNA IMAGEN ES UNA HUELLA
def es_huella_valida(path: str) -> bool:
    img = cv2.imread(path, cv2.IMREAD_GRAYSCALE)  # Carga imagen en escala de grises
    if img is None:
        return False                              # Imagen no encontrada o inválida
    edges = cv2.Canny(img, 100, 200)              # Detecta bordes con algoritmo de Canny
    return int(np.sum(edges > 0)) > EDGE_THRESHOLD  # Verifica si hay suficientes bordes (estructura de huella)

# —————————————————————————————
# DERIVAR UNA CLAVE A PARTIR DE LOS BYTES DE LA IMAGEN DE HUELLA
def derivar_clave(bytes_huella: bytes) -> bytes:
    kdf = PBKDF2HMAC(                             # Usamos PBKDF2 para derivar una clave segura
        algorithm=hashes.SHA256(),               # Algoritmo de hash SHA-256
        length=32,                               # Longitud deseada de la clave (32 bytes = 256 bits)
        salt=SALT,                               # Salt fijo definido arriba
        iterations=ITERATIONS,                   # Iteraciones para dificultar ataques por fuerza bruta
    )
    return base64.urlsafe_b64encode(kdf.derive(bytes_huella))  # Codifica en base64 para usar con Fernet

# —————————————————————————————
# FUNCIÓN PRINCIPAL
def main():
    # Construye rutas completas a los archivos de huella y mensaje
    path_huella = os.path.join(BASE_DIR, HUELLA_FN)
    path_in     = os.path.join(BASE_DIR, INPUT_TOKEN)

    # Validaciones iniciales de existencia de archivos
    if not os.path.isfile(path_huella):
        print(f"❌ No se encontró la imagen: {path_huella}")
        return
    if not os.path.isfile(path_in):
        print(f"❌ No se encontró el archivo cifrado: {path_in}")
        return
    if not es_huella_valida(path_huella):
        print("❌ La imagen no parece una huella dactilar válida.")
        return

    # Lee los bytes de la imagen de huella y deriva la clave de cifrado
    with open(path_huella, "rb") as f:
        huella_bytes = f.read()
    clave = derivar_clave(huella_bytes)         # Deriva clave desde la imagen
    fernet = Fernet(clave)                      # Crea objeto Fernet para descifrar

    # Intenta descifrar el mensaje cifrado usando la clave derivada
    try:
        with open(path_in, "rb") as f:
            token = f.read()
        mensaje = fernet.decrypt(token)         # Descifra el mensaje
        print("🔓 Autenticación exitosa. Mensaje:")
        print(mensaje.decode())                 # Muestra mensaje descifrado
    except InvalidToken:
        print("❌ Huella no coincide. Acceso denegado.")  # Fallo de autenticación o clave incorrecta

# —————————————————————————————
# PUNTO DE ENTRADA DEL SCRIPT
if __name__ == "__main__":
    main()
