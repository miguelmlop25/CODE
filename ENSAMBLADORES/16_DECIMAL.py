# Solicita al usuario ingresar el número binario de punto flotante de 16 bits
binario = input("Ingresa un número binario de punto flotante de 16 bits: ")

# Verifica que la longitud de la entrada sea de 16 bits
if len(binario) != 16:
    print("El número binario debe tener 16 bits.")
else:
    # Divide el número binario en las partes correspondientes: signo, exponente y mantisa
    signo = int(binario[0])  # El primer bit es el signo (0 para positivo, 1 para negativo)
    exponente = binario[1:6]  # Los siguientes 5 bits son el exponente
    mantisa = binario[6:]  # Los últimos 10 bits son la mantisa

    # Convierte las partes a números enteros
    exponente_decimal = 0
    for i in range(len(exponente)):
        exponente_decimal += int(exponente[i]) * (2 ** (len(exponente) - 1 - i))

    mantisa_decimal = sum(int(mantisa[i]) * 2 ** -(i + 1) for i in range(len(mantisa)))

    # Calcula el valor decimal final
    valor_decimal = (-1) ** signo * (1 + mantisa_decimal) * 2 ** (exponente_decimal - 15)

    # Imprime el resultado
    print("El número decimal equivalente es:", valor_decimal)
