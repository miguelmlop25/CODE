# Importación de módulos necesarios para criptografía de curva elíptica
from cryptography.hazmat.primitives import hashes                          # Para aplicar funciones hash
from cryptography.hazmat.primitives.asymmetric import ec                  # Para generar claves y firmas con ECC
from cryptography.hazmat.primitives import serialization                  # Para convertir claves a formatos estándar (PEM)
from cryptography.exceptions import InvalidSignature                      # Para manejar errores si la firma no es válida

# 1. Generar par de claves con curva elíptica SECP256R1
private_key = ec.generate_private_key(ec.SECP256R1())                      # Genera una clave privada ECC
public_key = private_key.public_key()                                     # Deriva la clave pública correspondiente

# 2. Serializar claves a formato PEM (útil para almacenar o transferir claves)
pem_priv = private_key.private_bytes(                                     # Serializa la clave privada en formato PEM
    encoding=serialization.Encoding.PEM,                                  # Codificación PEM
    format=serialization.PrivateFormat.PKCS8,                             # Formato estándar PKCS8
    encryption_algorithm=serialization.NoEncryption()                     # Sin cifrado (clave en texto claro)
)

pem_pub = public_key.public_bytes(                                        # Serializa la clave pública en formato PEM
    encoding=serialization.Encoding.PEM,                                  # Codificación PEM
    format=serialization.PublicFormat.SubjectPublicKeyInfo                # Formato estándar para claves públicas
)

# Mostrar claves en consola
print("Clave privada PEM:")
print(pem_priv.decode())                                                  # Imprime la clave privada en formato legible
print("Clave pública PEM:")
print(pem_pub.decode())                                                   # Imprime la clave pública en formato legible

# 3. Firmar un mensaje usando ECDSA con hash SHA-256
mensaje = b"Este es un mensaje secreto"                                   # Mensaje a firmar (en bytes)
signature = private_key.sign(                                             # Firma digital del mensaje
    mensaje,
    ec.ECDSA(hashes.SHA256())                                             # Usa el algoritmo ECDSA con función hash SHA-256
)
print(f"Firma ({len(signature)} bytes):", signature.hex())                # Imprime la firma en hexadecimal y su tamaño

# 4. Verificar la firma con la clave pública
try:
    public_key.verify(                                                    # Verifica que la firma es válida para el mensaje
        signature,
        mensaje,
        ec.ECDSA(hashes.SHA256())                                         # Debe usar el mismo algoritmo y hash que al firmar
    )
    print("✔ Firma válida")                                               # Si no lanza excepción, la firma es válida
except InvalidSignature:
    print("✘ Firma inválida")                                             # Si la firma no coincide, lanza excepción
