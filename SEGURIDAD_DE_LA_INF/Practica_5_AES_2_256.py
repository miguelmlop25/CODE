from Crypto.Cipher import AES
from Crypto.Util.Padding import unpad

def descifrar(archivo_cifrado, archivo_clave):
    # Leer clave de 32 bytes (256 bits) desde archivo
    with open(archivo_clave, 'rb') as f:
        clave = f.read()  # Ahora espera 32 bytes
    
    # Leer archivo cifrado: primeros 16 bytes son el IV
    with open(archivo_cifrado, 'rb') as f:
        contenido = f.read()
        iv = contenido[:16]
        texto_cifrado = contenido[16:]

    # Configurar cifrador en modo CBC
    cipher = AES.new(clave, AES.MODE_CBC, iv)
    
    # Descifrar y remover padding
    texto_descifrado = unpad(cipher.decrypt(texto_cifrado), AES.block_size)
    
    print("Texto descifrado:", texto_descifrado.decode())

# Ejemplo de uso con AES-256
if __name__ == "__main__":
    descifrar("cifrado_256.bin", "clave_256.bin")  # Nombres actualizados