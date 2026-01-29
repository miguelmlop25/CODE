; CONFIG 
__CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF

LIST P = 16F877A
#include <P16F877A.INC>

ORG 0x00
BSF STATUS, RP0 
BCF STATUS, RP0

; Initializar puertos limpiando latches B'00000000'
; Initializar puertos PORTA, PORTB, PORTC, PORTD, y PORTE
CLRF PORTA  
CLRF PORTB 
CLRF PORTC
CLRF PORTD
CLRF PORTE

; Valores usados  1:input-entrada, 0:output-salida   
; Configurar puertos C, D y E como entradas
BSF STATUS, RP0 ; Cambiar al banco 1
MOVLW b'11111111' ; Cargar un valor de 0xFF (todos los bits en 1)
MOVWF TRISC ; Configurar todos los pines de PORTC como entradas
MOVLW b'11111111' 
MOVWF TRISD ; Configurar todos los pines de PORTD como entradas
MOVLW b'11111111' 
MOVWF TRISE ; Configurar todos los pines de PORTE como entradas
BCF STATUS, RP0 ; Volver al banco 0

; Configurar puertos A y B como salidas
BSF STATUS, RP0 ; Cambiar al banco 1
MOVLW b'000000' ; Cargar un valor de 0 (todos los bits en 0)
MOVWF TRISA ; Configurar todos los pines de PORTA como salidas
MOVLW b'00000000' ; Cargar un valor de 0 (todos los bits en 0)
MOVWF TRISB ; Configurar todos los pines de PORTB como salidas
BCF STATUS, RP0 ; Volver al banco 0

; bucle principal
INICIO_OPCODE:
   
    MOVF PORTE, W   ; Leer el valor del Puerto E
    XORLW b'000'    ; Comparar el valor ingresado en el puerto E con el número 000
    BTFSC STATUS, Z ; Saltar si el resultado es cero (son iguales)
    GOTO OPERACION1 ; Realizar la operacion SUMA

    MOVF PORTE, W   ; Leer el valor del Puerto E
    XORLW b'001'    ; Comparar el valor ingresado en el puerto E con el número 001
    BTFSC STATUS, Z ; Saltar si el resultado es cero (son iguales)
    GOTO OPERACION2 ; Realizar la operacion RESTA

    MOVF PORTE, W   ; Leer el valor del Puerto E
    XORLW b'010'    ; Comparar el valor ingresado en el puerto E con el número 010
    BTFSC STATUS, Z ; Saltar si el resultado es cero (son iguales)
    GOTO OPERACION3 ; Realizar la operacion AND
   
    MOVF PORTE, W   ; Leer el valor del Puerto E
    XORLW b'011'    ; Comparar el valor ingresado en el puerto E con el número 011
    BTFSC STATUS, Z ; Saltar si el resultado es cero (son iguales)
    GOTO OPERACION4 ; Realizar la operacion XOR

    MOVF PORTE, W   ; Leer el valor del Puerto E
    XORLW b'100'    ; Comparar el valor ingresado en el puerto E con el número 100
    BTFSC STATUS, Z ; Saltar si el resultado es cero (son iguales)
    GOTO OPERACION5 ; Realizar la operacion OR 

    MOVF PORTE, W   ; Leer el valor del Puerto E
    XORLW b'101'    ; Comparar el valor ingresado en el puerto E con el número 101
    BTFSC STATUS, Z ; Saltar si el resultado es cero (son iguales)
    GOTO OPERACION6 ; Realizar la operacion NOT

    GOTO INICIO_OPCODE
    
   
OPERACION1:
    ; INSTRUCCIONES PARA REALIZAR LA 'SUMA'
SumaLoop:    
    SUMA EQU 0x20  ; Variable para almacenar la suma
    ; Leer el valor del Puerto C
    MOVF PORTC, W  ; Mover el valor de PORTC al registro W
    MOVWF SUMA     ; Almacenar el valor en la variable SUMA
    ; Leer el valor del Puerto D
    MOVF PORTD, W  ; Mover el valor de PORTD al registro W
    ADDWF SUMA, F  ; Sumar el valor de PORTD a SUMA  
    ; Mostrar el resultado de la suma en el puerto B
    MOVF SUMA, W   ; Mover el valor de SUMA al registro W 
    CLRF PORTB     ; Limpiar el Puerto B antes de mostrar el resultado
    MOVWF PORTB    ; Mostrar el resultado en PORTB 
    ; Verificar si el resultado es mayor a 8 bits
    BTFSS STATUS, C ; Verificar el bit de acarreo (C)
    GOTO SaltaDesbordamiento ; Saltar si no hay desbordamiento 
    ; Si hay desbordamiento, encender el bit 0 del puerto A
    BSF PORTA, 0 ; Encender el bit 0 de PORTA
    GOTO ContinuarSuma
SaltaDesbordamiento:
    ; Si no hay desbordamiento apagar el bit 0 del puerto A
    BCF PORTA, 0
ContinuarSuma:
    GOTO INICIO_OPCODE
    GOTO SumaLoop
    ; FIN SUMA
    

OPERACION2:
    ; INSTRUCCIONES PARA REALIZAR LA RESTA
RestaLoop:    
    RESTA EQU 0x21  ; Variable para almacenar la resta
    ; Leer el valor del Puerto C
    MOVF PORTC, W  ; Mover el valor de PORTC al registro W
    MOVWF RESTA    ; Almacenar el valor en la variable RESTA
    ; Leer el valor del Puerto D
    MOVF PORTD, W  ; Mover el valor de PORTD al registro W
    SUBWF RESTA, F ; Restar el valor de PORTD a RESTA  
    ; Mostrar el resultado de la resta en el puerto B
    MOVF RESTA, W  ; Mover el valor de RESTA al registro W 
    CLRF PORTB     ; Limpiar Puerto B antes de mostrar el resultado
    MOVWF PORTB    ; Mostrar el resultado en PORTB 
    ; Verificar si el resultado es negativo
    BTFSS STATUS, C ; Verificar el bit de acarreo (C)
    GOTO ResultadoNegativo ; Saltar si es negativo
    ; Si es positivo, apagar el bit 0 del puerto A
    BCF PORTA, 0 ; Apagar el bit 0 de PORTA
    GOTO ContinuarResta
ResultadoNegativo:
    ; Si es negativo, encender el bit 0 del puerto A
    BSF PORTA, 0 ; Encender el bit 0 de PORTA
ContinuarResta:
    GOTO INICIO_OPCODE
    GOTO RestaLoop
    ; FIN RESTA 
 
    
OPERACION3:
    ; INSTRUCCIONES PARA REALIZAR LA OPERACION LOGICA 'AND'
ANDLoop:    
    AND EQU 0x22  ; Variable para almacenar la operacion logica
    ; Leer el valor del Puerto C
    MOVF PORTC, W ; Mover el valor de PORTC al registro W
    MOVWF AND     ; Almacenar el valor en la variable AND
    ; Leer el valor del Puerto D
    MOVF PORTD, W ; Mover el valor de PORTD al registro W
    ANDWF AND, F  ; Operacion AND entre el valor de PORTC y el valor de PORTD  
    ; Mostrar el resultado de AND en el puerto B
    MOVF AND, W   ; Mover el valor de AND al registro W 
    CLRF PORTB    ; Limpiar Puerto B antes de mostrar el resultado    
    MOVWF PORTB   ; Mostrar el resultado en PORTB 
    GOTO INICIO_OPCODE
    GOTO ANDLoop
    ; FIN AND 
    

OPERACION4:
    ; INSTRUCCIONES PARA REALIZAR LA OPERACION LOGICA 'XOR'
XORLoop:    
    XOR EQU 0x23   ; Variable para almacenar la operacion logica
    ; Leer el valor del Puerto C
    MOVF PORTC, W  ; Mover el valor de PORTC al registro W
    MOVWF XOR      ; Almacenar el valor en la variable XOR
    ; Leer el valor del Puerto D
    MOVF PORTD, W  ; Mover el valor de PORTD al registro W
    XORWF XOR, F   ; Operacion XOR entre el valor de PORTC y el valor de PORTD  
    ; Mostrar el resultado de XOR en el puerto B
    MOVF XOR, W    ; Mover el valor de XOR al registro W 
    CLRF PORTB     ; Limpiar Puerto B antes de mostrar el resultado
    MOVWF PORTB    ; Mostrar el resultado en PORTB 
    GOTO INICIO_OPCODE
    GOTO XORLoop
    ; FIN XOR

    
OPERACION5:
    ; INSTRUCCIONES PARA REALIZAR LA OPERACION LOGICA 'IOR'
IORLoop:    
    IOR EQU 0x24   ; Variable para almacenar la operacion logica
    ; Leer el valor del Puerto C
    MOVF PORTC, W  ; Mover el valor de PORTC al registro W
    MOVWF IOR      ; Almacenar el valor en la variable IOR
    ; Leer el valor del Puerto D
    MOVF PORTD, W  ; Mover el valor de PORTD al registro W
    IORWF IOR, F   ; Operacion IOR entre el valor de PORTC y el valor de PORTD  
    ; Mostrar el resultado de IOR en el puerto B
    MOVF IOR, W    ; Mover el valor de IOR al registro W 
    CLRF PORTB     ; Limpiar Puerto B antes de mostrar el resultado
    MOVWF PORTB    ; Mostrar el resultado en PORTB 
    GOTO INICIO_OPCODE
    GOTO IORLoop
    ; FIN IOR

    
OPERACION6:
    ; INSTRUCCIONES PARA REALIZAR LA OPERACION LOGICA 'NOT' 'COMPLEMENTO'
COMLoop:    
    COM EQU 0x25   ; Variable para almacenar la operacion logica
    ; Leer el valor del Puerto C
    MOVF PORTC, W  ; Mover el valor de PORTC al registro W
    MOVWF COM      ; Almacenar el valor en la variable COM    
    COMF COM       ; Operacion NOT (complemento) con el valor de PORTC
    ; Mostrar el resultado de COM en el puerto B
    MOVF COM, W    ; Mover el valor de COM al registro W 
    CLRF PORTB     ; Limpiar Puerto B antes de mostrar el resultado
    MOVWF PORTB    ; Mostrar el resultado en PORTB 
    GOTO INICIO_OPCODE
    GOTO COMLoop
    ; FIN COM

    
END