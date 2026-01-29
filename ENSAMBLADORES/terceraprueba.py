def decimal_a_binario_fraccionario(decimal, bits_fraccionarios):
    binario_fraccionario = ""
    for _ in range(bits_fraccionarios):
        decimal *= 2
        if decimal >= 1:
            binario_fraccionario += "1"
            decimal -= 1
        else:
            binario_fraccionario += "0"
    return binario_fraccionario

def decimal_a_punto_flotante_16_bits(numero):
    if numero >= 0:
        signo = "0"
    else:
        signo = "1"
        numero = abs(numero)

    entero = int(numero)
    fraccionario = numero - entero

    binario_entero = bin(entero)[2:]
    binario_fraccionario = decimal_a_binario_fraccionario(fraccionario, 10)

    exponente = len(binario_entero) - 1

    mantisa = binario_entero[1:] + binario_fraccionario

    while len(mantisa) < 10:
        mantisa += "0"

    return signo + binario_entero[0] + mantisa[:10] + " " + mantisa[10:]

numero_decimal = float(input("Ingrese un número decimal: "))
punto_flotante_16_bits = decimal_a_punto_flotante_16_bits(numero_decimal)
print(f"El número en punto flotante de 16 bits es: {punto_flotante_16_bits}")
