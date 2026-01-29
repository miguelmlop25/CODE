def binario_a_decimal(binario):
    try:
        if set(binario) - {'0', '1', '.'} or binario.count('.') > 1:
            raise ValueError


        decimal = 0
        punto = binario.find(".")
        
   
        parte_entera = binario[:punto]
        for i in range(len(parte_entera)):
            bit = int(parte_entera[i])
            decimal += bit * (2 ** (len(parte_entera) - i - 1))
    
        parte_decimal = binario[punto+1:punto+4] if punto != -1 else ""  
        for i in range(len(parte_decimal)):
            bit = int(parte_decimal[i])
            decimal += bit * (2 ** -(i + 1))
        
        return round(decimal, 3)
    except ValueError:
        return None

def decimal_a_octal(decimal):
    try:
        entero = int(decimal)
        
        octal_entero = ""
        while entero > 0:
            residuo = entero % 8
            octal_entero = str(residuo) + octal_entero
            entero //= 8
        
        octal_decimal = ""
        parte_decimal = decimal - int(decimal)
        for _ in range(3):  
            parte_decimal *= 8
            digito = int(parte_decimal)
            octal_decimal += str(digito)
            parte_decimal -= digito
        
        return octal_entero + "." + octal_decimal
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
      
        binario = input("Ingresa un número binario (s para salir): ")

        if binario.lower() == 's':
            break

     
        decimal = binario_a_decimal(binario)

        if decimal is None:
            print("El número ingresado no es correcto, ingresa un número binario fraccionario válido.")
        else:
       
            octal = decimal_a_octal(decimal)
            hexadecimal = decimal_a_hexadecimal(decimal)

            print(f"Decimal: {decimal}")
            print(f"Octal: {octal}")
            print(f"Hexadecimal: {hexadecimal}")
    except KeyboardInterrupt:
        print("\nSaliendo...")
        break