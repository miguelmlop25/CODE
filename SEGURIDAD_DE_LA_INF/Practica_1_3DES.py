from Crypto.Cipher import DES3
from Crypto.Util.Padding import pad, unpad
from Crypto.Random import get_random_bytes

# Generar clave de 24 bytes (3DES necesita 168 bits)
key = get_random_bytes(24)

# Generar IV (8 bytes para DES3)
iv = get_random_bytes(8)

# Crear objeto cifrador 3DES en modo CBC
cipher = DES3.new(key, DES3.MODE_CBC, iv)

# Mensaje a cifrar (añadimos padding para que sea múltiplo de 8 bytes)
mensaje = b"Hola ingenieros de vuelata a la Uni"
mensaje_padded = pad(mensaje, DES3.block_size)  # block_size = 8

# Cifrar
texto_cifrado = cipher.encrypt(mensaje_padded)
print("Texto cifrado (hex):", texto_cifrado.hex())

# Descifrar (usamos MISMO IV y clave)
decipher = DES3.new(key, DES3.MODE_CBC, iv)
texto_descifrado_padded = decipher.decrypt(texto_cifrado)
texto_descifrado = unpad(texto_descifrado_padded, DES3.block_size)

print("Texto descifrado:", texto_descifrado.decode())