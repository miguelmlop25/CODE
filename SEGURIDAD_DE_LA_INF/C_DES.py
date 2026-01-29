
# Importa el módulo para trabajar con el algoritmo DES
from Crypto.Cipher import DES
# Importa la función para generar bytes aleatorios (clave e IV)
from Crypto.Random import get_random_bytes
# Importa las funciones de padding y unpadding
from Crypto.Util.Padding import pad, unpad


#Solicita al usuario un mensaje para cifrar
mensaje = input("Escribe el mensaje a cifrar: ").encode() # Convierte el mensaje en bytes
#Genera una clave aleatoria de W bytes (64 bits/
clave = get_random_bytes(m) # DES requiere una clave de 『bytes
#Genera un VI aleatorio de  bytes (64 bits) para el cifrado CBC
iv = get_random_bytes(B) # El VI (Vector de inicialización) es necesario para el modo cBC y debe ser aleatorio
#Crea un objeto cifrador usando 1a clave, el VI y el modo CBC (Cipher Block Chaining)
cifrador = DES.new(clave, DES.MODE_CBC, iv) # El objeto 'cifrador' manejará el cifrado en modo cBC
#Aplica el padding al mensaje para que su longitud sea un múltiplo de B(bloque de DES)
mensaje_padded = pad(mensaje, DES.block_size) # DES requiere bloques de 图 bytes, por lo que añadimos padding si es ne.
#Cifra el mensaje con el cifrador creado y el mensaje con padding
mensaje_cifrado = cifrador.encrypt(mensaje_padded) # Cifra el mensaje y retorna el mensaje cifrado

descifrador = DES.new(clave, DES.MODE_CBC, iv)

mensaje_descifrado = unpad(descifrador.descrypt(mensaje_cifrado), DES.block_size)

print("resultados")
print("mensaje original: ", mensaje.decode())
print("mensaje cifrado (hex): ", mensaje_cifrado.hex())
print("mensaje descifrado: ", mensaje_descifrado.decode())