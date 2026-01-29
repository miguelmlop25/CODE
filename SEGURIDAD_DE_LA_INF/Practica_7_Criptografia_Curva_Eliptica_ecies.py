from tinyec import registry                      # Registro de curvas elípticas estándar
from tinyec.ec import Point                      # Clase para representar puntos en la curva
import secrets                                   # Para generar valores aleatorios seguros
import hashlib                                   # Para funciones hash (SHA-256)
from Crypto.Cipher import AES                    # Para cifrado simétrico con AES

# -------- FUNCIONES AUXILIARES --------

def derive_aes_key(shared_secret: Point) -> bytes:
    # Deriva una clave AES de 16 bytes a partir del valor X del punto compartido
    x_bytes = int.to_bytes(shared_secret.x, 32, 'big')     # Convierte coordenada X a bytes (32 bytes, big endian)
    return hashlib.sha256(x_bytes).digest()[:16]           # Aplica SHA-256 y toma los primeros 16 bytes como clave AES

def encrypt_ECIES(pubKey: Point, plaintext: bytes) -> dict:
    # Cifra un mensaje con ECIES usando la clave pública del receptor

    # 1. Generar clave efímera (clave privada aleatoria y su punto público)
    curve = registry.get_curve('secp256r1')                # Selecciona la curva elíptica SECP256R1
    eph_priv = secrets.randbelow(curve.field.n)            # Clave privada efímera aleatoria
    eph_pub = eph_priv * curve.g                           # Clave pública efímera (punto sobre la curva)

    # 2. Derivar secreto compartido (clave efímera * clave pública del receptor)
    shared_secret = eph_priv * pubKey                      # Punto secreto compartido
    aes_key = derive_aes_key(shared_secret)                # Derivar clave AES a partir del secreto compartido

    # 3. Cifrar el mensaje con AES-GCM
    cipher = AES.new(aes_key, AES.MODE_GCM)                # AES en modo GCM (autenticado)
    ciphertext, tag = cipher.encrypt_and_digest(plaintext) # Cifra y genera tag de autenticidad

    return {                                               # Devuelve datos necesarios para el descifrado
        'ciphertext': ciphertext,
        'tag': tag,
        'nonce': cipher.nonce,                             # Nonce generado automáticamente
        'eph_pub_x': eph_pub.x,                            # Coordenadas del punto efímero público (X, Y)
        'eph_pub_y': eph_pub.y
    }

def decrypt_ECIES(privKey: int, enc_dict: dict) -> bytes:
    # Descifra un mensaje cifrado con ECIES usando la clave privada del receptor

    curve = registry.get_curve('secp256r1')                # Mismo tipo de curva usada en cifrado
    eph_pub = Point(curve, enc_dict['eph_pub_x'], enc_dict['eph_pub_y'])  # Reconstruye el punto efímero público

    # 1. Derivar secreto compartido (clave privada del receptor * clave efímera pública)
    shared_secret = privKey * eph_pub                      # Punto secreto compartido
    aes_key = derive_aes_key(shared_secret)                # Derivar clave AES

    # 2. Descifrar con AES-GCM
    cipher = AES.new(aes_key, AES.MODE_GCM, nonce=enc_dict['nonce'])     # AES con mismo nonce
    plaintext = cipher.decrypt_and_verify(enc_dict['ciphertext'], enc_dict['tag'])  # Descifra y verifica tag
    return plaintext

# -------- USO DEL ECIES --------

# 1. Generar par de claves del receptor (clave privada y pública)
curve = registry.get_curve('secp256r1')                    # Selecciona curva SECP256R1
privKey = secrets.randbelow(curve.field.n)                # Clave privada aleatoria
pubKey = privKey * curve.g                                 # Clave pública asociada

mensaje = b"Mensaje ultrasecreto"                          # Mensaje a cifrar
enc = encrypt_ECIES(pubKey, mensaje)                       # Cifrado con ECIES usando clave pública del receptor
print("Texto cifrado:", enc['ciphertext'].hex())           # Muestra texto cifrado en hexadecimal

# 2. Descifrar el mensaje con la clave privada
dec = decrypt_ECIES(privKey, enc)                          # Descifra usando la clave privada
print("Texto descifrado:", dec.decode())                   # Muestra el mensaje original descifrado
