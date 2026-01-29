import struct       # Módulo para trabajar con datos binarios empaquetados
import random       # Para generar valores aleatorios (por ejemplo, la S-box)
import pickle       # Para guardar datos binarios (como el cifrado y la S-box) en un archivo

# Genera una tabla S-box aleatoria (sustituciones)
def generate_sboxes():
    sbox = list(range(256))    # Crea una lista con los números del 0 al 255
    random.shuffle(sbox)       # Mezcla la lista aleatoriamente
    return sbox                # Devuelve la S-box generada

# Transformación pseudo-Hadamard, usada en para difundir bits
def pseudo_hadamard_transform(a, b):
    return (a + b) & 0xFFFFFFFF, (a + 2 * b) & 0xFFFFFFFF

# Función F: toma un entero de 32 bits y lo transforma usando la S-box
def F_function(R, sbox):
    # Extrae los 4 bytes individuales de R y los transforma usando la S-box
    r0 = sbox[(R >> 24) & 0xFF]
    r1 = sbox[(R >> 16) & 0xFF]
    r2 = sbox[(R >> 8) & 0xFF]
    r3 = sbox[R & 0xFF]
    # Reconstruye un entero de 32 bits a partir de los bytes transformados
    return ((r0 << 24) | (r1 << 16) | (r2 << 8) | r3) & 0xFFFFFFFF

# Expande la clave original en subclaves que se usarán en las rondas de cifrado
def key_expansion(key_bytes):
    # Divide la clave en bloques de 4 bytes (32 bits) y los convierte en enteros
    key_words = [int.from_bytes(key_bytes[i:i+4], 'big') for i in range(0, len(key_bytes), 4)]
    subkeys = []
    for i in range(40):  # Genera 40 subclaves
        # Se usa una constante mágica 0x9E3779B9 (relacionada con el número áureo)
        subkey = (key_words[i % len(key_words)] + i * 0x9E3779B9) & 0xFFFFFFFF
        subkeys.append(subkey)
    return subkeys

# Función principal de cifrado de un bloque de 128 bits usando una clave de 128/192/256 bits
def twofish_encrypt_block(plaintext, key):
    assert len(plaintext) == 16         # Asegura que el bloque sea de 128 bits (16 bytes)
    assert len(key) in (16, 24, 32)     # Valida que la clave tenga un tamaño correcto

    sbox = generate_sboxes()            # Genera una S-box aleatoria
    subkeys = key_expansion(key)        # Expande la clave en subclaves

    # Divide el texto plano en 4 partes de 4 bytes (32 bits cada uno)
    R = [int.from_bytes(plaintext[i:i+4], 'big') for i in range(0, 16, 4)]

    # Primera ronda: mezcla con las primeras 4 subclaves
    for i in range(4):
        R[i] ^= subkeys[i]

    # 16 rondas de cifrado
    for r in range(16):
        # Aplica la función F a los dos primeros bloques
        t0 = F_function(R[0], sbox)
        t1 = F_function(R[1], sbox)
        # Aplica la transformación pseudo-Hadamard
        f0, f1 = pseudo_hadamard_transform(t0, t1)
        # Mezcla con subclaves
        f0 ^= subkeys[8 + 2*r]
        f1 ^= subkeys[8 + 2*r + 1]

        # Aplica a los otros dos bloques
        R[2] ^= f0
        R[3] ^= f1

        # Rotación de registros para la siguiente ronda
        R = [R[2], R[3], R[0], R[1]]

        # Realiza rotaciones bit a bit para más confusión
        R[2] = ((R[2] >> 1) | (R[2] << 31)) & 0xFFFFFFFF
        R[3] = ((R[3] << 1) | (R[3] >> 31)) & 0xFFFFFFFF

    # Mezcla final con las últimas 4 subclaves
    for i in range(4):
        R[i] ^= subkeys[36 + i]

    # Convierte los bloques R nuevamente a bytes
    ciphertext = b''.join([r.to_bytes(4, 'big') for r in R])
    return ciphertext, sbox

# Bloque principal que se ejecuta si el archivo es llamado directamente
if __name__ == "__main__":
    random.seed(42)  # Fija la semilla aleatoria para reproducibilidad

    key = b"clave16bytes1111"           # Clave de 16 bytes (128 bits)
    plaintext = b"textoplano123456"     # Texto plano de 16 bytes (128 bits)

    print("Mensaje original:", plaintext)

    # Cifra el texto
    ciphertext, sbox = twofish_encrypt_block(plaintext, key)
    print(" Texto cifrado   :", ciphertext.hex())

    # Guarda el texto cifrado y la S-box en un archivo binario
    with open("encrypted_data.bin", "wb") as f:
        pickle.dump((ciphertext, sbox), f)
    print(" Datos guardados en 'encrypted_data.bin'")
