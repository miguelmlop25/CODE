def hexadecimalValido(numero):
    return all(char in "0123456789ABCDEF" for char in numero)

def hexadecimal_a_decimal(numeroHexadecimal):
    resultadoDecimal = 0
    h = 0
    for digit in reversed(numeroHexadecimal):
        resultadoDecimal += int(digit, 16) * (16 ** h)
        h += 1
    return resultadoDecimal

def decimal_a_binario(numero_decimal):
    resultado_binario = ""
    while numero_decimal > 0:
        resto = numero_decimal % 2
        resultado_binario = str(resto) + resultado_binario
        numero_decimal //= 2
    return resultado_binario

def decimal_a_octal(numero_decimal):
    resultado_octal = ""
    while numero_decimal > 0:
        resto = numero_decimal % 8
        resultado_octal = str(resto) + resultado_octal
        numero_decimal //= 8
    return resultado_octal

def main():
    hexadecimal_ingresado = input("Ingresa un número hexadecimal: ")
    
    if not hexadecimalValido(hexadecimal_ingresado):
        print("El número ingresado no es correcto, ingresa un número hexadecimal válido.")
        return
    
    decimal = hexadecimal_a_decimal(hexadecimal_ingresado)
    binario = decimal_a_binario(decimal)
    octal = decimal_a_octal(decimal)
    
    print(f"Decimal: {decimal}")
    print(f"Binario: {binario}")
    print(f"Octal: {octal}")

if __name__ == "__main__":
    main()
