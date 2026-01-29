def caesar_bruteforce(ciphertext):
    
    # Alfabeto en mayúsculas
    alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    
    for shift in range(26):
        # Para ir construyendo el mensaje en claro con un shift particular
        decrypted_text = ""
        
        for char in ciphertext:
            # Si es una letra, le aplicamos la rotación
            if char in alphabet:
                # Índice de la letra dentro del alfabeto
                old_index = alphabet.index(char)
                # Calculamos el nuevo índice (rotado)
                new_index = (old_index - shift) % 26
                # Agregamos la letra desencriptada
                decrypted_text += alphabet[new_index]
            else:
                # Si no es una letra (por ej. espacio), se deja igual
                decrypted_text += char
        
        # Imprimir el shift y el texto resultante
        print(f"Shift {shift:2d} -> {decrypted_text}")

# Texto dado
cipher_text = "NSLSNWNF JS HTRUZYFHNTS"

caesar_bruteforce(cipher_text)