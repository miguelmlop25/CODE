def octalValido(numero):
    return all(char in "01234567" for char in numero)

def octal_a_decimal(numeroOctal):
    resultado_decimal = 0
    o = 0
    for digit in reversed(numeroOctal):
        resultado_decimal += int(digit) * (8 ** o)
        o += 1
    return resultado_decimal

def decimal_a_binario(numero_decimal):
    resultado_binario = ""
    while numero_decimal > 0:
        resto = numero_decimal % 2
        resultado_binario = str(resto) + resultado_binario
        numero_decimal //= 2
    return resultado_binario

def decimal_a_hexadecimal(numero_decimal):
    hexadecimal_nums = "0123456789ABCDEF"
    resultado_hexadecimal = ""
    while numero_decimal > 0:
        resto = numero_decimal % 16
        resultado_hexadecimal = hexadecimal_nums[resto] + resultado_hexadecimal
        numero_decimal //= 16
    return resultado_hexadecimal

def main():
    octal_ingresado = input("Ingresa un número octal: ")
    
    if not octalValido(octal_ingresado):
        print("El número ingresado no es correcto, ingresa un número octal válido.")
        return
    
    decimal = octal_a_decimal(octal_ingresado)
    binario = decimal_a_binario(decimal)
    hexadecimal = decimal_a_hexadecimal(decimal)
    
    print(f"Decimal: {decimal}")
    print(f"Binario: {binario}")
    print(f"Hexadecimal: {hexadecimal}")

if __name__ == "__main__":
    main()
