# Texto original
mensaje = "A"   # Un solo carácter para simplificar

# Convertir el carácter a su valor en bits
mensaje_bits = format(ord(mensaje), '08b') # 'A' -> 65 -> '01000001'

# Simular una "clave" en bits (de la misma longitud)
clave_bits = '10101010'  # 8 bits

# Aplicar XOR entre el mensaje y la clave
resultado_bits = ''.join(str(int(m) ^ int(k)) for m, k in zip(mensaje_bits, clave_bits))  

# Mostrar resultados
print("Mensaje original:", mensaje)
print("Mensaje en bits: ", mensaje_bits)
print("Clave en bits:   ", clave_bits)
print("Resultado XOR:   ", resultado_bits)

# Convertir de vuelta a texto
resultado_decimal = int(resultado_bits, 2)
mensaje_cifrado = chr(resultado_decimal)  
print("Mensaje cifrado (como carácter):", mensaje_cifrado)
