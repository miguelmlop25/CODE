def octal_a_decimal(octal):
    try:
        decimal = 0
        punto = octal.find(".")
        
        parte_entera = octal[:punto]
        for i in range(len(parte_entera)):
            if parte_entera[i] not in '01234567':
                raise ValueError("El número ingresado no es correcto, ingresa un número octal fraccionario válido.")
            digito = int(parte_entera[i])
            decimal += digito * (8 ** (len(parte_entera) - i - 1))
        
        if punto != -1:
            parte_decimal = octal[punto+1:punto+4]  
            for i in range(len(parte_decimal)):
                if parte_decimal[i] not in '01234567':
                    raise ValueError("El número ingresado no es correcto, ingresa un número octal fraccionario válido.")
                digito = int(parte_decimal[i])
                decimal += digito * (8 ** -(i + 1))
        
        return round(decimal, 3)
    except ValueError as e:
        print(e)
        return None

def decimal_a_binario(decimal):
    try:
        entero = int(decimal)
        
        binario_entero = ""
        while entero > 0:
            residuo = entero % 2
            binario_entero = str(residuo) + binario_entero
            entero //= 2
        
        binario_decimal = ""
        parte_decimal = decimal - int(decimal)
        for _ in range(3):  
            parte_decimal *= 2
            bit = int(parte_decimal)
            binario_decimal += str(bit)
            parte_decimal -= bit
        
        return binario_entero + "." + binario_decimal
    except ValueError:
        return None

def decimal_a_hexadecimal(decimal):
    try:
        entero = int(decimal)
        
        hexadecimal_entero = ""
        while entero > 0:
            residuo = entero % 16
            if residuo < 10:
                hexadecimal_entero = str(residuo) + hexadecimal_entero
            else:
                hexadecimal_entero = chr(ord('A') + residuo - 10) + hexadecimal_entero
            entero //= 16
        
        hexadecimal_decimal = ""
        parte_decimal = decimal - int(decimal)
        for _ in range(3):  
            parte_decimal *= 16
            digito = int(parte_decimal)
            if digito < 10:
                hexadecimal_decimal += str(digito)
            else:
                hexadecimal_decimal += chr(ord('A') + digito - 10)
            parte_decimal -= digito
        
        return hexadecimal_entero + "." + hexadecimal_decimal
    except ValueError:
        return None

while True:
    try:
        octal = input("Ingresa un número octal: ")

        decimal = octal_a_decimal(octal)

        if decimal is not None:
            binario = decimal_a_binario(decimal)
            hexadecimal = decimal_a_hexadecimal(decimal)

            print(f"Decimal: {decimal:.3f}")
            print(f"Binario: {binario}")
            print(f"Hexadecimal: {hexadecimal}")
    except KeyboardInterrupt:
        print("\nSaliendo...")
        break