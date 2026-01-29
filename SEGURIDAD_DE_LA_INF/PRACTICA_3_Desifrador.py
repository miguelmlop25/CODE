# Importamos módulos necesarios
import struct  # Para manipular datos binarios (aunque aquí no se usa directamente)
import pickle  # Para cargar datos serializados desde un archivo binario

# Transformación pseudo-Hadamard: se usa para mezclar dos valores de forma reversible
def pseudo_hadamard_transform(a, b):
    return (a + b) & 0xFFFFFFFF, (a + 2 * b) & 0xFFFFFFFF

# Función F que aplica sustituciones usando una S-box generada en el cifrado
def F_function(R, sbox):
    r0 = sbox[(R >> 24) & 0xFF]  # Extrae el byte más significativo
    r1 = sbox[(R >> 16) & 0xFF]  # Segundo byte
    r2 = sbox[(R >> 8) & 0xFF]   # Tercer byte
    r3 = sbox[R & 0xFF]          # Byte menos significativo
    return ((r0 << 24) | (r1 << 16) | (r2 << 8) | r3) & 0xFFFFFFFF  # Reconstruye un entero de 32 bits

# Expansión de clave: genera 40 subclaves a partir de la clave principal
def key_expansion(key_bytes):
    key_words = [int.from_bytes(key_bytes[i:i+4], 'big') for i in range(0, len(key_bytes), 4)]  # Divide la clave en bloques de 4 bytes
    subkeys = []
    for i in range(40):  # Genera 40 subclaves
        subkey = (key_words[i % len(key_words)] + i * 0x9E3779B9) & 0xFFFFFFFF  # Aplica constante para dispersión
        subkeys.append(subkey)
    return subkeys

# Función para descifrar un bloque de 16 bytes usando el algoritmo Twofish simplificado
def twofish_decrypt_block(ciphertext, key, sbox):
    assert len(ciphertext) == 16  # Verifica que el bloque tenga 16 bytes
    assert len(key) in (16, 24, 32)  # Verifica longitud válida de la clave

    subkeys = key_expansion(key)  # Expande la clave a subclaves
    R = [int.from_bytes(ciphertext[i:i+4], 'big') for i in range(0, 16, 4)]  # Divide el texto cifrado en 4 palabras de 4 bytes

    # Fase de desmezcla con subclaves finales
    for i in range(4):
        R[i] ^= subkeys[36 + i]

    # 16 rondas de descifrado (en orden inverso al cifrado)
    for r in reversed(range(16)):
        # Inversión de rotaciones realizadas durante el cifrado
        R[2] = ((R[2] << 1) | (R[2] >> 31)) & 0xFFFFFFFF  # Rotación inversa izquierda
        R[3] = ((R[3] >> 1) | (R[3] << 31)) & 0xFFFFFFFF  # Rotación inversa derecha

        R = [R[2], R[3], R[0], R[1]]  # Reorganización de registros

        # Reaplica función F y la transformación para deshacer mezcla
        t0 = F_function(R[0], sbox)
        t1 = F_function(R[1], sbox)
        f0, f1 = pseudo_hadamard_transform(t0, t1)
        f0 ^= subkeys[8 + 2*r]
        f1 ^= subkeys[8 + 2*r + 1]

        R[2] ^= f0
        R[3] ^= f1

    # Fase de desmezcla con subclaves iniciales
    for i in range(4):
        R[i] ^= subkeys[i]

    # Reconstrucción del texto plano como bytes
    plaintext = b''.join([r.to_bytes(4, 'big') for r in R])
    return plaintext

# Bloque principal: se ejecuta si el script es llamado directamente
if __name__ == "__main__":
    key = b"clave16bytes1111"  # Clave utilizada (debe ser igual a la usada en el cifrado)

    # Carga del texto cifrado y la S-box desde archivo
    with open("encrypted_data.bin", "rb") as f:
        ciphertext, sbox = pickle.load(f)

    print("Texto cifrado (hex):", ciphertext.hex())  # Muestra el texto cifrado en formato hexadecimal

    decrypted = twofish_decrypt_block(ciphertext, key, sbox)  # Realiza el descifrado
    print(" Texto descifrado    :", decrypted)  # Muestra el texto plano original
