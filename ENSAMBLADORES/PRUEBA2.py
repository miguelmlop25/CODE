def decimal_a_binario_punto_flotante(decimal):
    # Verificar si el número es negativo
    if decimal < 0:
        signo = '1'
        decimal = abs(decimal)
    else:
        signo = '0'

    # Dividir el número en parte entera y parte decimal
    parte_entera = int(decimal)
    parte_decimal = decimal - parte_entera

    # Función para convertir parte entera a binario
    def entero_a_binario(entero):
        if entero == 0:
            return '0'
        binario = ''
        while entero > 0:
            bit = entero % 2
            binario = str(bit) + binario
            entero = entero // 2
        return binario

    # Convertir la parte entera en binario
    parte_entera_binaria = entero_a_binario(parte_entera)

    # Convertir la parte decimal en binario con 10 bits
    parte_decimal_binaria = ''
    precision = 10
    while parte_decimal > 0 and len(parte_decimal_binaria) < precision:
        parte_decimal *= 2
        bit = int(parte_decimal)
        parte_decimal_binaria += str(bit)
        parte_decimal -= bit

    # Calcular el exponente en binario (desplazamiento de 5 bits)
    exponente = len(parte_entera_binaria) - 1
    exponente_binario = entero_a_binario(exponente + 15).zfill(5)

    # Combinar los componentes para obtener el número binario final
    numero_binario = signo + exponente_binario + parte_entera_binaria[1:] + parte_decimal_binaria

    # Limitar el resultado a 16 bits
    numero_binario = numero_binario[:16]

    return numero_binario

# Solicitar al usuario ingresar un número decimal
numero_decimal = float(input("Ingresa un número decimal: "))

# Convertir el número decimal en binario de punto flotante de 16 bits
binario_punto_flotante = decimal_a_binario_punto_flotante(numero_decimal)

# Imprimir el resultado
print(f"El número binario de punto flotante de {numero_decimal} es: {binario_punto_flotante}")
