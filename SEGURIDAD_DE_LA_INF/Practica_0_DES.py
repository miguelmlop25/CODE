# CIFRADO DES

# Importa el módulo para trabajar con el algoritmo DES
from Crypto.Cipher import DES
# Importa la función para generar bytes aleatorios (clave e IV)
from Crypto.Random import get_random_bytes
# Importa las funciones de padding y unpadding
from Crypto.Util.Padding import pad, unpad
 

# Solicita al usuario un mensaje para cifrar
mensaje = input("Escribe el mensaje a cifrar: ").encode() # Convierte el mensaje en bytes

#Genera una clave aleatoria de 8 bytes (64 bits)
clave = get_random_bytes(8) # DES requiere una clave de 8 bytes

#Genera un VI aleatorio de 8 bytes (64 bits) para el cifrado CBC
iv = get_random_bytes(8) # El VI (Vector de inicialización) es necesario para el modo CBC y debe ser aleatorio

#Crea un objeto cifrador usando la clave, el VI y el modo CBC (Cipher Block Chaining)
cifrador = DES.new(clave, DES.MODE_CBC, iv) # El objeto 'cifrador' manejará el cifrado en modo CBC

#Aplica el padding al mensaje para que su longitud sea un múltiplo de 8 (bloque de DES)
mensaje_padded = pad(mensaje, DES.block_size) # DES requiere bloques de 8 bytes, por lo que añadimos padding si es necesario

#Cifra el mensaje con el cifrador creado y el mensaje con padding
mensaje_cifrado = cifrador.encrypt(mensaje_padded) # Cifra el mensaje y retorna el mensaje cifrado

#Para descifrar, creamos un nuevo descifrador con la misma clave e VI  
descifrador = DES.new(clave, DES.MODE_CBC, iv) # Usamos la misma clave y VI para el proceso de descifrado  

#Descifra el mensaje cifrado y elimina el padding  
mensaje_descifrado = unpad(descifrador.decrypt(mensaje_cifrado), DES.block_size) # Deshace el cifrado y elimina el padding  

#Muestra los resultados  
print("\n--- RESULTADOS ---")  
print("Mensaje original:     ", mensaje.decode()) # Muestra el mensaje original  
print("Mensaje cifrado (hex):", mensaje_cifrado.hex()) # Muestra el mensaje cifrado en formato hexadecimal  
print("Mensaje descifrado:   ", mensaje_descifrado.decode()) # Muestra el mensaje descifrado  