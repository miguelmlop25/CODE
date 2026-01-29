import random

def generar_bits(n):
    """Genera una lista de n bits aleatorios (0 o 1)."""
    return [random.randint(0, 1) for _ in range(n)]

def generar_bases(n):
    """Genera una lista de n bases aleatorias ('+' para recta, 'x' para diagonal)."""
    return [random.choice(['+', 'x']) for _ in range(n)]

def medir_qubit(bit, base_emisor, base_receptor):
    """Simula la medición de un qubit."""
    if base_emisor == base_receptor:
        return bit  # Si las bases coinciden, se mide correctamente
    else:
        return random.randint(0, 1)  # Si no, resultado aleatorio

# --- Simulación BB84 ---

# Paso 1: Emisor genera bits y bases aleatorias
n = 20  # Número de bits/qubits a enviar
bits_emisor = generar_bits(n)
bases_emisor = generar_bases(n)

# Paso 2: Receptor elige bases aleatorias para medir
bases_receptor = generar_bases(n)

# Paso 3: Receptor mide los qubits
bits_receptor = [medir_qubit(bits_emisor[i], bases_emisor[i], bases_receptor[i]) for i in range(n)]

# Paso 4: Comparan las bases públicamente (no revelan los bits)
indices_bases_iguales = [i for i in range(n) if bases_emisor[i] == bases_receptor[i]]

# Paso 5: Forman la clave secreta usando los bits donde las bases coincidieron
clave_emisor = [bits_emisor[i] for i in indices_bases_iguales]
clave_receptor = [bits_receptor[i] for i in indices_bases_iguales]

# --- Resultados ---
print("Bits del Emisor: ", bits_emisor)
print("Bases del Emisor: ", bases_emisor)
print("Bases del Receptor: ", bases_receptor)
print("Bits del Receptor: ", bits_receptor)
print("Índices bases iguales:", indices_bases_iguales)
print("Clave del Emisor: ", clave_emisor)
print("Clave del Receptor: ", clave_receptor)