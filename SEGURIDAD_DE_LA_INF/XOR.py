
mensaje="A"

mensaje_bits = format(ord(mensaje), '08b')

clave_bits = '10101010'

resultado_bits = ''.join(str(int(m) ^  int (k)) for m, k in zip(mensaje_bits, clave_bits))

print("mensaje original", mensaje)
print("mensaje en bits: ", mensaje_bits)
print("clave en bits: ", clave_bits)
print("resultado XOR: ", resultado_bits)
