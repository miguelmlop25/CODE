import sys
def decimal_a_binario_punto_flotante(decimal):
    if decimal < 0:
        signo = '1'
        decimal = abs(decimal)
    else:
        signo = '0'
    parte_entera = int(decimal)
    parte_decimal = decimal - parte_entera

    def entero_a_binario(entero):
        if entero == 0:
            return '0'
        binario = ''
        while entero > 0:
            bit = entero % 2
            binario = str(bit) + binario
            entero = entero // 2
        return binario
    parte_entera_binaria = entero_a_binario(parte_entera)
    parte_decimal_binaria = ''
    for _ in range(10):
        parte_decimal *= 2
        bit = int(parte_decimal)
        parte_decimal_binaria += str(bit)
        parte_decimal -= bit
    exponente = len(parte_entera_binaria) - 1
    exponente_binario = entero_a_binario(exponente + 15).zfill(5)
    numero_binario = signo + exponente_binario + parte_entera_binaria[1:] + parte_decimal_binaria
    numero_binario = numero_binario[:16]
    return numero_binario

numero_decimal = float(input("Ingresa un número decimal: "))
if numero_decimal == 0:
    print("El número en punto flotante, reservado para el 0 es: 0000000000000000")
    sys.exit()
else:  
    binario_punto_flotante = decimal_a_binario_punto_flotante(numero_decimal)
    print(f"El número en punto flotante  es: {binario_punto_flotante}")