from Crypto.Cipher import AES
from Crypto.Random import get_random_bytes
from Crypto.Util.Padding import pad

def cifrar(texto, archivo_salida):
    # Generar clave de 32 bytes (256 bits) para AES-256
    clave = get_random_bytes(32)  # Cambiado de 16 a 32 bytes para AES-256
    iv = get_random_bytes(16)     # IV siempre es de 16 bytes (tamaño de bloque AES)
    
    # Configurar cifrador en modo CBC con clave e IV
    cipher = AES.new(clave, AES.MODE_CBC, iv)
    
    # Procesar texto: codificar a bytes, añadir padding y cifrar
    texto_bytes = texto.encode()
    texto_padded = pad(texto_bytes, AES.block_size)
    texto_cifrado = cipher.encrypt(texto_padded)

    # Guardar IV + texto cifrado en archivo binario
    with open(archivo_salida, 'wb') as f:
        f.write(iv + texto_cifrado)

    # Guardar clave en archivo (ahora de 32 bytes)
    with open("clave_256.bin", 'wb') as f:  # Nombre actualizado
        f.write(clave)

    print(f"Texto cifrado guardado en: {archivo_salida}")
    print("Clave guardada en: clave_256.bin")  # Actualizado a 256

# Ejemplo de uso con AES-256
if __name__ == "__main__":
    mensaje = "Este es un mensaje secreto con AES 256 en lugar de AES 128"
    cifrar(mensaje, "cifrado_256.bin")  # Nombre actualizado