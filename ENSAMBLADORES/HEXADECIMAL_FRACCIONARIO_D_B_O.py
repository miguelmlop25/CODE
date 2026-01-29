def hexadecimal_a_decimal(hexadecimal):
    try:
        decimal = 0
        punto = hexadecimal.find(".")
  
        parte_entera = hexadecimal[:punto]
        parte_entera = parte_entera.upper()  
        for i in range(len(parte_entera)):
            if parte_entera[i] not in '0123456789ABCDEF':
                raise ValueError("Entrada inválida. Introduce un número hexadecimal válido.")
            
            if parte_entera[i].isdigit():
                digito = int(parte_entera[i])
            else:
                digito = ord(parte_entera[i]) - ord('A') + 10
            decimal += digito * (16 ** (len(parte_entera) - i - 1))
        

        if punto != -1:
            parte_decimal = hexadecimal[punto+1:punto+4]  #
            parte_decimal = parte_decimal.upper()
            for i in range(len(parte_decimal)):
                if parte_decimal[i] not in '0123456789ABCDEF':
                    raise ValueError("Entrada inválida. Introduce un número hexadecimal válido.")
                
                if parte_decimal[i].isdigit():
                    digito = int(parte_decimal[i])
                else:
                    digito = ord(parte_decimal[i]) - ord('A') + 10
                decimal += digito * (16 ** -(i + 1))
        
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

while True:
    try:
      
        hexadecimal = input("Ingresa un número hexadecimal (s para salir): ")

        if hexadecimal.lower() == 's':
            break

       
        decimal = hexadecimal_a_decimal(hexadecimal)

        if decimal is not None:
       
            binario = decimal_a_binario(decimal)
            octal = decimal_a_octal(decimal)

      
            print(f"Decimal: {decimal:.3f}")
            print(f"Binario: {binario}")
            print(f"Octal: {octal}")
    except KeyboardInterrupt:
        print("\nSaliendo...")
        break