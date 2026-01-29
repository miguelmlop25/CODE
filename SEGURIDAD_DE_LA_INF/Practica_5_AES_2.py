# CÓDIGO DE DESCIFRADO (AES-128)
# Importar bibliotecas necesarias
from Crypto.Cipher import AES    # Para usar el algoritmo AES
from Crypto.Util.Padding import unpad  # Para eliminar el padding después de descifrar

def descifrar(archivo_cifrado, archivo_clave):
    # Lectura de la clave desde archivo
    with open(archivo_clave, 'rb') as f:
        clave = f.read()  # Lee la clave de 16 bytes (128 bits)
    
    # Lectura del archivo cifrado que contiene IV + texto cifrado
    with open(archivo_cifrado, 'rb') as f:
        contenido = f.read()
        iv = contenido[:16]  # Los primeros 16 bytes son el IV
        texto_cifrado = contenido[16:]  # El resto es el texto cifrado
    
    # Configuración del cifrador en modo CBC con misma clave e IV
    cipher = AES.new(clave, AES.MODE_CBC, iv)
    
    # Proceso de descifrado:
    texto_descifrado = cipher.decrypt(texto_cifrado)  # Descifra el contenido
    texto_plano = unpad(texto_descifrado, AES.block_size)  # Elimina el padding
    
    # Muestra el resultado convertido a texto legible
    print("Texto descifrado:", texto_plano.decode())

# Ejemplo de uso
if __name__ == "__main__":
    descifrar("cifrado_128.bin", "clave_128.bin")  # Llama a la función con archivos generados