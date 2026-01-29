def validar_numero(numero):
    try:
        float(numero)
        return True
    except ValueError:
        return False

def decimal_fraccionario_a_binario(numero):
    parte_entera, parte_fraccionaria = str(numero).split('.')
    parte_entera_bin = bin(int(parte_entera))[2:]
    parte_fraccionaria_bin = ""
    
    parte_fraccionaria = float('.' + parte_fraccionaria)
    for _ in range(3):  
        parte_fraccionaria *= 2
        bit = int(parte_fraccionaria)
        parte_fraccionaria_bin += str(bit)
        parte_fraccionaria -= bit
    
    return parte_entera_bin + '.' + parte_fraccionaria_bin

def decimal_fraccionario_a_octal(numero):
    parte_entera, parte_fraccionaria = str(numero).split('.')
    parte_entera_octal = oct(int(parte_entera))[2:]
    parte_fraccionaria_octal = ""
    
    parte_fraccionaria = float('.' + parte_fraccionaria)
    for _ in range(3):  
        parte_fraccionaria *= 8
        digit = int(parte_fraccionaria)
        parte_fraccionaria_octal += str(digit)
        parte_fraccionaria -= digit
    
    return parte_entera_octal + '.' + parte_fraccionaria_octal

def decimal_fraccionario_a_hexadecimal(numero):
    parte_entera, parte_fraccionaria = str(numero).split('.')
    parte_entera_hex = hex(int(parte_entera))[2:]
    parte_fraccionaria_hex = ""
    
    parte_fraccionaria = float('.' + parte_fraccionaria)
    for _ in range(3):  
        parte_fraccionaria *= 16
        digit = int(parte_fraccionaria)
        parte_fraccionaria_hex += str(hex(digit))[2:]
        parte_fraccionaria -= digit
    
    return parte_entera_hex + '.' + parte_fraccionaria_hex

numero_decimal = input("Ingrese un número decimal fraccionario: ")

if validar_numero(numero_decimal):
    numero_decimal = float(numero_decimal)
    numero_binario = decimal_fraccionario_a_binario(numero_decimal)
    numero_octal = decimal_fraccionario_a_octal(numero_decimal)
    numero_hexadecimal = decimal_fraccionario_a_hexadecimal(numero_decimal)
    
    print(f"Binario: {numero_binario}")
    print(f"Octal: {numero_octal}")
    print(f"Hexadecimal: {numero_hexadecimal}")
else:
    print("El número ingresado no es correcto, ingresa un número decimal fraccionario válido.")
