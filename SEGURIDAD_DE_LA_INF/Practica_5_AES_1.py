# CÓDIGO DE CIFRADO (AES-128)
# Importar bibliotecas necesarias
from Crypto.Cipher import AES          # Para usar el algoritmo AES
from Crypto.Random import get_random_bytes  # Generación de números aleatorios seguros
from Crypto.Util.Padding import pad    # Para rellenar el texto y cumplir con el tamaño de bloque

def cifrar(texto, archivo_salida):
    # Generación de clave e IV (Vector de Inicialización)
    clave = get_random_bytes(16)  # Genera clave aleatoria de 128 bits (16 bytes)
    iv = get_random_bytes(16)     # Genera IV aleatorio de 16 bytes (requerido para CBC)
    
    # Configuración del cifrador AES en modo CBC con la clave e IV generados
    cipher = AES.new(clave, AES.MODE_CBC, iv)
    
    # Procesamiento del texto plano:
    texto_bytes = texto.encode()  # Convierte el texto a bytes
    texto_padded = pad(texto_bytes, AES.block_size)  # Añade padding para alinear a tamaño de bloque AES (16 bytes)
    texto_cifrado = cipher.encrypt(texto_padded)  # Realiza el cifrado
    
    # Escritura del IV y texto cifrado en archivo binario
    with open(archivo_salida, 'wb') as f:
        f.write(iv + texto_cifrado)  # IV se escribe al inicio para uso en descifrado
    
    # Guardado de la clave en archivo separado (necesario para el descifrado)
    with open("clave_128.bin", 'wb') as f:
        f.write(clave)

    # Informe de salida al usuario
    print(f"Texto cifrado guardado en: {archivo_salida}")
    print("Clave guardada en: clave_128.bin")

# Ejemplo de uso
if __name__ == "__main__":
    mensaje = "Este es un mensaje secreto con AES 128"
    cifrar(mensaje, "cifrado_128.bin")  # Llamada a la función con texto de ejemplo