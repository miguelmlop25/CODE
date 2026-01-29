#!/usr/bin/env python3
"""
Registra la huella dactilar desde huella_buena.png y cifra el mensaje.
Genera mensaje.enc junto a los demás archivos.
"""

import os
import cv2
import numpy as np
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.kdf.pbkdf2 import PBKDF2HMAC
from cryptography.fernet import Fernet
import base64

# —————————————————————————————
# CONFIGURACIÓN (modifica aquí si cambias de ruta o nombre de archivo)
BASE_DIR      = r"C:\Users\migue\Downloads"  # Carpeta base donde están los archivos
HUELLA_FN     = "huella_buena.png"           # Imagen que contiene la huella a registrar
OUTPUT_TOKEN  = "mensaje.enc"                # Archivo de salida cifrado
# —————————————————————————————

# Parámetros criptográficos
SALT           = b"mi_salt_fija_1234"        # Sal para el KDF (no debe cambiarse luego)
ITERATIONS     = 100_000                     # Iteraciones del KDF (mayor = más seguro)
EDGE_THRESHOLD = 1000                        # Umbral mínimo de bordes para validar huella

def es_huella_valida(path: str) -> bool:
    """Comprueba que la imagen tenga muchos bordes (aprox. huella dactilar)."""
    img = cv2.imread(path, cv2.IMREAD_GRAYSCALE)  # Carga la imagen en escala de grises
    if img is None:
        return False  # Imagen no válida o no existe
    edges = cv2.Canny(img, 100, 200)              # Detecta bordes con Canny
    return int(np.sum(edges > 0)) > EDGE_THRESHOLD  # Valida si hay suficientes bordes

def derivar_clave(bytes_huella: bytes) -> bytes:
    """Deriva la clave para Fernet a partir de los bytes de imagen."""
    kdf = PBKDF2HMAC(
        algorithm=hashes.SHA256(),   # Algoritmo hash SHA-256
        length=32,                   # Longitud de la clave derivada (32 bytes)
        salt=SALT,                   # Sal definida
        iterations=ITERATIONS,       # Número de iteraciones
    )
    return base64.urlsafe_b64encode(kdf.derive(bytes_huella))  # Codifica en base64

def main():
    # Construye rutas absolutas a los archivos
    path_huella = os.path.join(BASE_DIR, HUELLA_FN)
    path_out    = os.path.join(BASE_DIR, OUTPUT_TOKEN)

    # Verifica que la imagen exista
    if not os.path.isfile(path_huella):
        print(f"❌ No se encontró la imagen: {path_huella}")
        return

    # Verifica que la imagen contenga una huella válida
    if not es_huella_valida(path_huella):
        print("❌ La imagen no parece una huella dactilar válida.")
        return

    # Lee la imagen como bytes para derivar la clave
    with open(path_huella, "rb") as f:
        huella_bytes = f.read()

    # Deriva la clave de cifrado a partir de los bytes de la huella
    clave = derivar_clave(huella_bytes)

    # Cifra el mensaje fijo usando Fernet y la clave derivada
    token = Fernet(clave).encrypt(b"Bienvenido a este documento")

    # Escribe el mensaje cifrado en un archivo
    with open(path_out, "wb") as f:
        f.write(token)

    print(f"✅ Huella registrada y mensaje cifrado en:\n   {path_out}")

# Punto de entrada principal
if __name__ == "__main__":
    main()
