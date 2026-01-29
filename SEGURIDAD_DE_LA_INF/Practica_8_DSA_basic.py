# ALGORITMO DE FIRMA DIGITAL DSA_BÁSICO


# * Este es el único código que proporcionó el equipo.
 
import random
import hashlib

# Parámetros públicos
p = 23  # número primo pequeño
q = 11  # factor primo de p-1 (22)
g = 2   # generador

# Generación de claves
def generar_claves_simplificado():
    """Genera claves pública y privada simplificadas para DSA."""
    print(f"Parámetros públicos fijos:\np = {p}\nq = {q}\ng = {g}")

    # Elegir un entero aleatorio secreto x (clave privada), donde 0 < x < q.
    # Clave privada (0 < x < q)
    x = random.randint(1, q - 1)
    print(f"\nClave privada (x): {x}")

    # Calcular la clave pública y = g^x mod p.
    y = pow(g, x, p)
    print(f"Clave pública (y): {y}")

    return (p, q, g, y), x

# Generación de firma
def generar_firma(mensaje, p, q, g, x):
    """Genera la firma digital para un mensaje."""
    while True:
        # Calcular el Hash del mensaje. Para simplicidad, usaremos (SHA-256)
        h = int(hashlib.sha256(mensaje.encode()).hexdigest(), 16) % q

        # Elegir un entero aleatorio secreto k (nonce), donde (0 < k < q)
        k = random.randint(1, q - 1)

        # Calcular r = (g^k mod p) mod q.
        r = pow(g, k, p) % q
        if r == 0:
            continue  # Intenta con un nuevo k

        # Calcular s = (k^-1 * (h + x * r)) mod q.
        # Uso del inverso multiplicativo modular de k módulo q.
        k_inv = pow(k, q-2, q)  # Pequeño teorema de Fermat: k^(q-2) mod q es el inverso si q es primo
        s = (k_inv * (h + x * r)) % q
        if s == 0:
            continue  # Intenta con un nuevo k

        return r, s

# Verificación de firma
def verificar_firma(mensaje, r, s, p, q, g, y):
    """Verifica la validez de una firma DSA."""
    if not (0 < r < q and 0 < s < q):
        print("Firma inválida: r o s fuera de rango.")
        return False

    # Calcular el hash del mensaje
    h = int(hashlib.sha256(mensaje.encode()).hexdigest(), 16) % q

    # Calcular w = s^-1 mod q
    s_inv = pow(s, q-2, q) # Pequeño Teorema de Fermat

    # Calcular u1 = (h * w) mod q.
    u1 = (h * s_inv) % q

    # Calcular u2 = (r * w) mod q.
    u2 = (r * s_inv) % q

    # Calcular v = (g^u1 * y^u2 mod p) mod q
    v = (pow(g, u1, p) * pow(y, u2, p)) % p % q

    # La firma es válida si v == r
    if v == r:
        print("\nFirma válida.")
        return True
    else:
        print("\nFirma inválida.")
        return False

if __name__ == "__main__":
    # Generación claves
    clave_publica, clave_privada = generar_claves_simplificado()
    p, q, g, y = clave_publica

    # Mensaje a firmar
    mensaje = "Kuako"
    print(f"\nMensaje a firmar: {mensaje}")

    # Generación de la firma
    r, s = generar_firma(mensaje, p, q, g, clave_privada)

    print(f"Firma generada:\nr = {r}\ns = {s}")

    if r is not None and s is not None:
        # Verificación de la  firma
        verificar_firma(mensaje, r, s, p, q, g, y)

        # Intentar Verificar con un mensaje modificado
        mensaje_modificado = "Kuako ha sido alterado."
        verificar_firma(mensaje_modificado, r, s, p, q, g, y)
    else:
        print("Error al generar la firma.")