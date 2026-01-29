# 
	Pedimos al usuario que ingrese el número binario
num_binario = input("Ingresa un número binario: ")

# Separamos la parte entera de la decimal (si existe)
partes = num_binario.split('.')
parte_entera = partes[0]
parte_decimal = partes[1] if len(partes) > 1 else ""

# Si la parte entera no se completa con ceros a la izquierda, los agrega
while len(parte_entera) % 4 != 0:
    parte_entera = "0" + parte_entera

# Convertimos la parte entera a hexadecimal
hexadecimal_entero = ""
for i in range(0, len(parte_entera), 4):
    grupo_binario = parte_entera[i:i+4]
    grupo_hexadecimal = hex(int(grupo_binario, 2))[2:].upper()
    hexadecimal_entero += grupo_hexadecimal

# Si la parte decimal es cero, terminamos aquí
if parte_decimal == "":
    print("El número binario", num_binario, "equivale al número hexadecimal", hexadecimal_entero)

# Si la parte decimal no es cero, convertimos la parte decimal a hexadecimal
else:
    # Si la parte decimal no se completa con ceros a la derecha, los agrega
    while len(parte_decimal) % 4 != 0:
        parte_decimal += "0"
    hexadecimal_decimal = ""
    for i in range(0, len(parte_decimal), 4):
        grupo_binario = parte_decimal[i:i+4]
        grupo_hexadecimal = hex(int(grupo_binario, 2))[2:].upper()
        hexadecimal_decimal += grupo_hexadecimal
    print("El número binario", num_binario, "equivale al número hexadecimal", hexadecimal_entero + "." + hexadecimal_decimal)

________________________________________________________________________

# Pedimos al usuario que ingrese el número binario
num_binario = input("Ingresa un número binario: ")

# Separamos la parte entera de la decimal (si existe)
partes = num_binario.split('.')
parte_entera = partes[0]
parte_decimal = partes[1] if len(partes) > 1 else ""

# Completamos la parte decimal si es necesario (para que tenga múltiplos de 3 dígitos)
while len(parte_decimal) % 3 != 0:
    parte_decimal += "0"

# Convertimos la parte entera a decimal
decimal_entera = 0
for i in range(len(parte_entera)):
    decimal_entera += int(parte_entera[i]) * 2**(len(parte_entera)-i-1)

# Convertimos la parte decimal a decimal
decimal_decimal = 0
for i in range(len(parte_decimal)):
    decimal_decimal += int(parte_decimal[i]) * 2**(-(i+1))

# Combinamos la parte entera y la parte decimal en un solo número decimal
num_decimal = decimal_entera + decimal_decimal

# Convertimos el número decimal a octal
parte_entera_octal = ""
while num_decimal >= 1:
    parte_entera_octal = str(int(num_decimal % 8)) + parte_entera_octal
    num_decimal //= 8

# Si la parte decimal es cero, terminamos aquí
if decimal_decimal == 0:
    print("El número binario", num_binario, "equivale al número octal", parte_entera_octal)

# Si la parte decimal no es cero, convertimos la parte decimal a octal
else:
    parte_decimal_octal = ""
    for i in range(3, len(parte_decimal)+1, 3):
        grupo = parte_decimal[i-3:i]
        num_grupo = 0
        for j in range(len(grupo)):
            num_grupo += int(grupo[j]) * 2**(len(grupo)-j-1)
        parte_decimal_octal += str(num_grupo)
    print("El número binario", num_binario, "equivale al número octal", parte_entera_octal + "." + parte_decimal_octal)


_________________________________

# Función para verificar si el número ingresado es decimal
def es_decimal(numero):
    try:
        float(numero)
        return True
    except ValueError:
        return False

# Función de conversion de un número decimal a su equivalente binario
def decimal_a_binario(decimal):
    # Comprueba si el número decimal es válido mediante la función es_decimal()
    if not es_decimal(decimal):
        # Si la entrada no es un número decimal, genera una excepción ValueError
        raise ValueError("El número ingresado no es un número decimal válido")
    elif float(decimal) % 1 != 0:
        # Si el número es decimal pero tiene parte fraccionaria, muestra una alerta y termina la función
        print("El número ingresado no puede tener parte fraccionaria")
        return
    # Si el número es decimal y no tiene parte fraccionaria, realiza la conversión a número octal con la siguiente fórmula.
    decimal = int(decimal)
    if decimal == 0:
        return '0'
    # Si el número es igual a cero retorna 0 
    elif decimal < 0:
        decimal = -decimal
        signo = '-'
    # Si el número es menor que 0 concatena el signo "-" indicando que es negativo     
    else:
        signo = ''
    binario = ''
    # Si el número no es menor, ni igual a cero el signo se queda vacio
    while decimal > 0:
        resto = decimal % 2
        # Obtiene el residuo mediante el modulo de la base del sistema binario.
        binario = str(resto) + binario
        # Añade el resto a la cadena binario mediante la función str
        decimal //= 2
        # Actualiza el valor decimal para cada iteración mediante la división entera
    # Devuelve el número binario resultante
    return signo + binario

# Programa principal que solicita al usuario introducir un número decimal para convertirlo en su equivalente binario
decimal = input("Introduce un número decimal: ")
if es_decimal(decimal):
    # Si el número es decimal, llama a la función decimal_a_binario() para convertir el número y mostrar el resultado
    binario = decimal_a_binario(decimal)
    if binario:
        print("El número decimal", decimal, "equivale al binario", binario)
else:
    # Si la entrada no es decimal, muestra un mensaje de error
    print("El número ingresado no es un número decimal válido")
______________________________________________


def es_decimal(numero):
    try:
        float(numero)
        return True
    except ValueError:
        return False

# Función de conversión de un número decimal a su equivalente octal
def decimal_a_octal(decimal):
    # Comprueba si el número decimal es válido mediante la función es_decimal()
    if not es_decimal(decimal):
        # Si la entrada no es un número decimal, genera una excepción ValueError
        raise ValueError("El número ingresado no es un número decimal válido")
    elif float(decimal) % 1 != 0:
        # Si el número es decimal pero tiene parte fraccionaria, muestra una alerta y termina la función
        print("El número ingresado no puede tener parte fraccionaria")
        return
    # Si el número es decimal y no tiene parte fraccionaria, realiza la conversión a número octal con la siguiente fórmula.
    decimal = int(decimal)
    if decimal == 0:
        return '0'
    # Si el número es igual a cero retorna 0 
    elif decimal < 0:
        decimal = -decimal
        signo = '-'
    # Si el número es menor que 0 concatena el signo "-" indicando que es negativo    
    else:
        signo = ''
    octal = ''
    # Si el número no es menor, ni igual a cero el signo se queda vacio
    while decimal > 0:
        resto = decimal % 8
        # Obtiene el residuo mediante el modulo de la base del sistema octal.
        octal = str(resto) + octal
        # Añade el resto a la cadena octal mediante la función str
        decimal //= 8
        # Actualiza el valor decimal para cada iteración mediante la división entera
    # Devuelve el número octal resultante
    return signo + octal

# Programa principal que solicita al usuario introducir un número decimal para convertirlo en su equivalente octal
decimal = input("Introduce un número decimal: ")
if es_decimal(decimal):
    # Si el número es decimal, llama a la función decimal_a_octal() para convertir el número y mostrar el resultado
    octal = decimal_a_octal(decimal)
    if octal:
        print("El número decimal", decimal, "equivale al octal", octal)
else:
    # Si la entrada no es un número decimal, muestra un mensaje de error
    print("El número ingresado no es un número decimal válido")
___________________________________________________________________


def es_decimal(numero):
    try:
        float(numero)
        return True
    except ValueError:
        return False

# Función para convertir un residuo a su equivalente hexadecimal
def residuo_a_hexadecimal(residuo):
    if residuo < 10:
        # Si el residuo es menor a 10, devuelve su valor como cadena
        return str(residuo)
    else:
        # Si el residuo es mayor o igual a 10, devuelve su valor en formato hexadecimal como cadena
        return chr(ord('A') + residuo - 10)

# Función de conversión de un número decimal a su equivalente hexadecimal
def decimal_a_hexadecimal(decimal):
    # Comprueba si el número decimal es válido mediante la función es_decimal()
    if not es_decimal(decimal):
        # Si la entrada no es un número decimal, genera una excepción ValueError
        raise ValueError("El número ingresado no es un número decimal válido")
    elif float(decimal) % 1 != 0:
        # Si el número es decimal pero tiene parte fraccionaria, muestra una alerta y termina la función
        print("El número ingresado no puede tener parte fraccionaria")
        return
    # Si el número es decimal y no tiene parte fraccionaria, realiza la conversión a número hexadecimal con la siguiente fórmula.
    decimal = int(decimal)
    if decimal == 0:
        return '0'
    # Si el número es igual a cero retorna 0 
    elif decimal < 0:
        decimal = -decimal
        signo = '-'
    # Si el número es menor que 0 concatena el signo "-" indicando que es negativo     
    else:
        signo = ''
    hexadecimal = ''
    # Si el número no es menor, ni igual a cero el signo se queda vacio
    while decimal > 0:
        residuo = decimal % 16
        # Obtiene el residuo mediante el modulo de la base del sistema hexadecimal.
        hexadecimal = residuo_a_hexadecimal(residuo) + hexadecimal
        # Añade el dígito hexadecimal a la cadena hexadecimal llamando a la función residuo_a_hexadecimal()
        decimal //= 16
        # Actualiza el valor decimal para cada iteración mediante la división entera
    # Devuelve el número hexadecimal resultante
    return signo + hexadecimal

# Programa principal que solicita al usuario introducir un número decimal para convertirlo en su equivalente hexadecimal
decimal = input("Introduce un número decimal: ")
if es_decimal(decimal):
    # Si el número es decimal, llama a la función decimal_a_hexadecimal() para convertir el número y mostrar el resultado
    hexadecimal = decimal_a_hexadecimal(decimal)
    if hexadecimal:
        print("El número decimal", decimal, "equivale al hexadecimal", hexadecimal)
else:
    # Si la entrada no es decimal, muestra un mensaje de error
    print("El número ingresado, no es un número decimal válido")
_______________________________________________________________________


octal_num = input("Enter an octal number: ")

# split octal number into integer and fractional parts
int_part, frac_part = octal_num.split('.') if '.' in octal_num else (octal_num, '')

# initialize variables
hex_int = ''
hex_frac = ''
hex_dict = {0: '0', 1: '1', 2: '2', 3: '3', 4: '4', 5: '5', 6: '6', 7: '7',
            8: '8', 9: '9', 10: 'A', 11: 'B', 12: 'C', 13: 'D', 14: 'E', 15: 'F'}

# convert integer part to decimal
decimal_int = 0
for i in range(len(int_part)):
    digit = int(int_part[i])
    decimal_int += digit * pow(8, len(int_part)-1-i)

# convert fractional part to decimal
decimal_frac = 0
for i in range(len(frac_part)):
    digit = int(frac_part[i])
    decimal_frac += digit * pow(8, -(i+1))

# convert decimal integer part to hexadecimal
while decimal_int > 0:
    remainder = decimal_int % 16
    hex_digit = hex_dict[remainder]
    hex_int = hex_digit + hex_int
    decimal_int //= 16

# convert decimal fractional part to hexadecimal
while decimal_frac > 0:
    product = decimal_frac * 16
    int_part = int(product)
    hex_digit = hex_dict[int_part]
    hex_frac += hex_digit
    decimal_frac = product - int_part

# print the hexadecimal number
if hex_frac != '':
    hex_num = hex_int + '.' + hex_frac
else :
    hex_num = hex_int

print("The hexadecimal representation of", octal_num, "is", hex_num)

____________________________________________________


dec = float(input("Escribe el número decimal: "))
#El limite es para limitar las cifras de la parte fraccionaria
limite = int(input("Escribe el número de cifras significativas para la parte fraccionaria (ingresa 0 si es entero): "))
# Obtiene el número entero y el número fraccionario que va despues del punto decimal
numEntero = int(dec)
numDecimal = dec - numEntero

# Transforma el número decimal entero a hexadecimal
hexEntero = ""
numEntero = int(numEntero)
while numEntero > 0:
    res = numEntero % 16
    if res < 10:
        hexEntero = str(res) + hexEntero
    else:
        hexEntero = chr(ord('A') + res - 10) + hexEntero
    numEntero //= 16

# Transforma la parte fraccionaria a hexadecimal
hexDec = ""

#transforma a tipo float para el calculo
numDecimal = float(numDecimal)
while numDecimal > 0:
    numDecimal *= 16
    x = int(numDecimal)
    if x < 10:
        hexDec += str(x)
    else:
        hexDec += chr(ord('A') + x - 10)
    numDecimal -= x
#Limita el número de digitos despues del punto
#hexDec = hexDec[:limite]
# Unimos el número entero con su parte decimal en caso de tenerla con sus cifras significativas
hexadecimal = hexEntero + "." + hexDec[:limite]


if limite == 0:
    print(f"El número en hexadecimal es: {hexEntero}")
else:
    print("El número hexadecimal es :", hexadecimal)

____________________________________________________

def hexadecimal_binario(hexadecimal):
    # limte para tomar solo las cifras significativas que quiera el usuario
    limite = int(input("Ingresa el número de cifras significativas para el calculo (ingresa 0 si es entero): "))
    # Dividimos la parte entera de la parte decimal del número
    HEXEntero, HEXDecimal = hexadecimal.split('.') if '.' in hexadecimal else (hexadecimal, '')
    # lista de equivalencias de hexadecimal a binario
    hexa_bin= {
        '0': '0000', '1': '0001',
        '2': '0010', '3': '0011',
        '4': '0100', '5': '0101',
        '6': '0110', '7': '0111',
        '8': '1000', '9': '1001',
        'A': '1010', 'B': '1011',
        'C': '1100', 'D': '1101',
        'E': '1110', 'F': '1111'
    }
  #Inicializamos las variables
    binEntero = ''
    binDecimal = ''

# Ciclo for que recorre cada digito del número hexadecimal y va agregando su número binario correspondiente
    for i in HEXEntero:
        binEntero += hexa_bin[i]

    for i in HEXDecimal:
        binDecimal += hexa_bin[i]
# Si el limite es 0 solo devolverá la parte entera
        if limite == 0:
            return binEntero
   #Une ambas partes para tener el número binario completo con el número de cifras significativas que pidio el usuario
    binario = binEntero + '.' + binDecimal[:limite]
    return binario
# Entrada del número hexadecimal
hexadecimal = input("Escribe el número hexadecimal: ")
binario = hexadecimal_binario(hexadecimal)
print("El número en binario es: ", binario)

_______________________________________________


def hexadecimal_octal():
    hexadecimal = input("Escribe el número hexadecimal: ")
    limite = int(input("Ingresa el número de cifras significativas para el calculo (ingresa 0 si es entero): "))
    # Dividimos la parte entera de la parte decimal del número
    HEXEntero, HEXDecimal = hexadecimal.split('.') if '.' in hexadecimal else (hexadecimal, '')
    # Primero transformamos el número hexadecimal a binario

    # Equivalencia de los números hexadecimales a binario
    hexa_bin = {
        '0': '0000', '1': '0001',
        '2': '0010', '3': '0011',
        '4': '0100', '5': '0101',
        '6': '0110', '7': '0111',
        '8': '1000', '9': '1001',
        'A': '1010', 'B': '1011',
        'C': '1100', 'D': '1101',
        'E': '1110', 'F': '1111'
    }
    # Inicializamos las variables de binario para la parte entera y fraccional
    binEntero = ''
    binDecimal = ''

    # Ciclo for que recorre la lista de equivalencias
    # Va agregando los número binarios equivalentes a la variable
    for i in HEXEntero:
        binEntero += hexa_bin[i]
    for i in HEXDecimal:
        binDecimal += hexa_bin[i]
        # Si el limite es 0 solo devuelve el número entero
        if limite == 0:
            return binEntero
        # Une ambas partes la entera y fraccionaria para el número binario final
    binario = binEntero + '.' + binDecimal

    numEntero, numDecimal = binario.split('.') if '.' in binario else (binario, '')
    # Transformamos la parte entera a octal
    octEntero = ''
    length = len(numEntero)
    # Se toma el número 3 ya que cada 3 digitos del número binario corresponden a uno octal
    while length % 3 != 0:
        numEntero = '0' + numEntero
        length += 1
    i = 0
    while i < length:
        digit = int(numEntero[i]) * 4 + int(numEntero[i + 1]) * 2 + int(numEntero[i + 2])
        octEntero += str(digit)
        i += 3

    # Transforma la parte fraccionaria a octal
    listaNumD = list(numDecimal)
    octDec = ''
    while listaNumD:
        # Al igual que en la parte entera tenemos que tomar 3 digitos para calcular
        tresDigitos = listaNumD[:3]
        # Agrega un cero si hace falta un digito para completar los 3
        while len(tresDigitos) < 3:
            tresDigitos.append('0')
        # transforma los 3 digitos de binario a octal
        octDec += str(int(''.join(tresDigitos), 2))

        listaNumD = listaNumD[3:]

    # Une las 2 partes si es fraccionario y si no se queda en el entero
    octal = octEntero + '.' + octDec[:limite]
    return octal


octal = hexadecimal_octxºxºal()
print("El número en octal es: ", octal)

_____________________________________________

dec = float(input("Escribe el número decimal: "))
#El limite es para limitar las cifras del número binario que
limite = int(input("Escribe el número de cifras significativas para la parte fraccionaria (ingresa 0 si es entero): "))
# Sacamos el número entero y el número fraccionario que va despues del punto decimal
numEntero = int(dec)
numDecimal = dec - numEntero

# Tranforma el número decimal entero a binario
binEntero = ""
while numEntero > 0:
    binEntero = str(numEntero % 2) + binEntero
    numEntero //= 2

# Transforma la parte de los decimales a binario
binDec = ""
while numDecimal > 0:
    numDecimal *= 2
    if numDecimal >= 1:
        binDec += "1"
        numDecimal -= 1
    else:
        binDec += "0"

# Unimos el número entero con su parte decimal en caso de tenerla y contendrá las cifras significativas ingresadas por el usuario
binario = binEntero + "." + binDec[:limite]

if limite == 0:
    print(f"El número en binario es: {binEntero}")
else:
    print("El número binario es :", binario)

__________________________________________

dec = float(input("Escribe el número decimal: "))
#El limite es para limitar las cifras del número octal que saldrá en la pantalla de salida
limite = int(input("Escribe el número de cifras significativas para la parte fraccionaria (ingresa 0 si es entero): "))
# Obtiene el número entero y el número fraccionario que va despues del punto decimal
numEntero = int(dec)
numDecimal = dec - numEntero
# Tranforma el número decimal entero a octal
octEntero = ""
numEntero = int(numEntero)
while numEntero > 0:
    residuo = numEntero % 8
    octEntero = str(residuo) + octEntero
    numEntero //= 8

# transforma el número decimal fraccionario a octal
octFrac = ""
numDecimal = float(numDecimal)
while numDecimal > 0:
    numDecimal *= 8
    x = int(numDecimal)
    octFrac += str(x)
    numDecimal -= x


# Unimos el número entero con su parte decimal en caso de tenerla
octal = octEntero + "." + octFrac
#Convertimos la cadena del número octal a un float
octal = float(octal)
#Para delimitar los números decimales que apareceran al final usamos la funcion round
octF = round(octal, limite)

if limite == 0:
    print(f"El número en octal es: {octEntero}")
else:
    print("El número octal es :", octF)

________________________________________________________

dec = float(input("Escribe el número decimal: "))
#El limite es para limitar las cifras de la parte fraccionaria
limite = int(input("Escribe el número de cifras significativas para la parte fraccionaria (ingresa 0 si es entero): "))
# Obtiene el número entero y el número fraccionario que va despues del punto decimal
numEntero = int(dec)
numDecimal = dec - numEntero

# Transforma el número decimal entero a hexadecimal
hexEntero = ""
numEntero = int(numEntero)
while numEntero > 0:
    res = numEntero % 16
    if res < 10:
        hexEntero = str(res) + hexEntero
    else:
        hexEntero = chr(ord('A') + res - 10) + hexEntero
    numEntero //= 16

# Transforma la parte fraccionaria a hexadecimal
hexDec = ""

#transforma a tipo float para el calculo
numDecimal = float(numDecimal)
while numDecimal > 0:
    numDecimal *= 16
    x = int(numDecimal)
    if x < 10:
        hexDec += str(x)
    else:
        hexDec += chr(ord('A') + x - 10)
    numDecimal -= x
#Limita el número de digitos despues del punto
#hexDec = hexDec[:limite]
# Unimos el número entero con su parte decimal en caso de tenerla con sus cifras significativas
hexadecimal = hexEntero + "." + hexDec[:limite]


if limite == 0:
    print(f"El número en hexadecimal es: {hexEntero}")
else:
    print("El número hexadecimal es :", hexadecimal)

__________________________________________________________


# Pedimos al usuario que ingrese el número octal
numero_octal = input("Ingresa un número octal con punto decimal: ")

# Verificamos que el número octal sea válido
if not all(c in "01234567." for c in numero_octal):
    print("Error: el número debe estar compuesto únicamente de dígitos del 0 al 7, y un punto decimal si lo tiene.")
else:
    # Separamos la parte entera de la parte decimal
    partes = numero_octal.split(".")
    if len(partes) == 1:
        # El número octal no tiene parte decimal
        parte_entera = partes[0]
        parte_decimal = ""
    else:
        # El número octal tiene parte decimal
        parte_entera = partes[0]
        parte_decimal = partes[1]

    # Verificamos que la parte entera y la parte decimal sean válidas
    if not all(digito in "01234567" for digito in parte_entera):
        print("Error: la parte entera debe estar compuesta únicamente de dígitos del 0 al 7.")
    elif not all(digito in "01234567" for digito in parte_decimal):
        print("Error: la parte decimal debe estar compuesta únicamente de dígitos del 0 al 7.")
    else:
        # Convertimos la parte entera a decimal
        decimal = 0
        potencia = len(parte_entera) - 1
        for digito in parte_entera:
            decimal += int(digito) * 8 ** potencia
            potencia -= 1

        # Convertimos la parte decimal a decimal
        if parte_decimal:
            potencia = -1
            for digito in parte_decimal:
                decimal += int(digito) * 8 ** potencia
                potencia -= 1

        # Verificamos que el número decimal esté dentro del rango permitido
        if decimal < 0 or decimal > 255:
            print("Error: el número decimal debe estar en el rango de 0 a 255.")
        else:
            # Convertimos el número decimal a binario
            binario = ""
            while decimal != 0:
                resto = decimal % 2
                binario = str(resto) + binario
                decimal //= 2

            # Imprimimos el resultado
            print("El número binario equivalente es:", binario)
