def binarioValido(numero):
    return all(char == '0' or char == '1' for char in numero)

def binario_a_decimal(numeroBinario):
    resultado_decimal = 0
    b = 0
    for digit in reversed(numeroBinario):
        if digit == '1':
            resultado_decimal += 2 ** b
        b += 1
    return resultado_decimal

def decimal_a_octal(numeroDecimal):
    octal_nums = "01234567"
    resultado_octal = ""
    while numeroDecimal > 0:
        resto = numeroDecimal % 8
        resultado_octal = octal_nums[resto] + resultado_octal
        numeroDecimal //= 8
    return resultado_octal

def decimal_a_hexadecimal(numeroDecimal):
    hexadecimal_nums = "0123456789ABCDEF"
    resultado_hexadecimal = ""
    while numeroDecimal > 0:
        resto = numeroDecimal % 16
        resultado_hexadecimal = hexadecimal_nums[resto] + resultado_hexadecimal
        numeroDecimal //= 16
    return resultado_hexadecimal

def main():
    binario_ingresado = input("Ingresa un número binario: ")
    
    if not binarioValido(binario_ingresado):
        print("El número ingresado no es correcto, ingresa un número binario válido.")
        return
    
    decimal = binario_a_decimal(binario_ingresado)
    octal = decimal_a_octal(decimal)
    hexadecimal = decimal_a_hexadecimal(decimal)
    
    print(f"Decimal: {decimal}")
    print(f"Octal: {octal}")
    print(f"Hexadecimal: {hexadecimal}")

if __name__ == "__main__":
    main()
