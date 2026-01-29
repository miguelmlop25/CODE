import sys
binario = input("Ingresa un número binario en punto flotante de 16 bits: ")

if len(binario) != 16:
    print("El número binario debe tener 16 bits.")
elif not binario.isdigit() or not all(bit in '01' for bit in binario):
    print("El número ingresado no es binario (solo se permiten 0 y 1).")
else:
    signo = int(binario[0])  
    exponente = binario[1:6]  
    mantisa = binario[6:]  

    exponente_decimal = 0
    for i in range(len(exponente)):
        exponente_decimal += int(exponente[i]) * (2 ** (len(exponente) - 1 - i))

    mantisa_decimal = sum(int(mantisa[i]) * 2 ** -(i + 1) for i in range(len(mantisa)))

    if signo == 1 and exponente == "11111" and mantisa == "1111111111":
        print("El resultado es NaN (Not-a-Number)")
        sys.exit()
    elif signo == 0 and exponente == "00000" and mantisa == "0000000000":
        print("El número decimal equivalente es: 0")    
        sys.exit()
    else:
        valor_decimal = (-1) ** signo * (1 + mantisa_decimal) * 2 ** (exponente_decimal - 15)
        print("El número decimal equivalente es:", valor_decimal)