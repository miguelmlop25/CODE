def decimalValido(numero):
    return all(char.isdigit() for char in numero)

def decimal_a_binario(numeroDecimal):
    resultado_binario = ""
    while numeroDecimal > 0:
        resto = numeroDecimal % 2
        resultado_binario = str(resto) + resultado_binario
        numeroDecimal //= 2
    return resultado_binario

def decimal_a_octal(numeroDecimal):
    resultado_octal = ""
    while numeroDecimal > 0:
        resto = numeroDecimal % 8
        resultado_octal = str(resto) + resultado_octal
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
    decimal_ingresado = input("Ingresa un número decimal: ")
    if not decimalValido(decimal_ingresado):
        print("El número ingresado no es correcto, ingresa un número decimal válido.")
        return
    
    numeroDecimal = int(decimal_ingresado)
    
    binario = decimal_a_binario(numeroDecimal)
    octal = decimal_a_octal(numeroDecimal)
    hexadecimal = decimal_a_hexadecimal(numeroDecimal)
    
    print(f"Binario: {binario}")
    print(f"Octal: {octal}")
    print(f"Hexadecimal: {hexadecimal}")

if __name__ == "__main__":
    main()
