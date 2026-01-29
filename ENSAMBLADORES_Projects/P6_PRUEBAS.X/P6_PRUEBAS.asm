    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
    LIST P = 16F877A
    #include<P16F877A.INC>

    CBLOCK 0x20

    ENDC

    ORG 0x00
    BSF STATUS, RP0 ; banco 1
    MOVLW b'00000000'
    MOVWF TRISB         ; PORTB Salidas
    MOVLW b'00000000'
    MOVWF TRISC         ; PORTC Salidas
    CLRF TRISD	; PORTD salidas
    MOVLW b'11111111'	; Pto A, entradas
    MOVWF TRISA
    MOVLW b'00001110'   ; ADCON1 solo canal 0 analógico
			; Left justified
			; TAD = Fosc / 8
    MOVWF ADCON1
    BCF STATUS, RP0 ; banco 0
    CLRF PORTD
    CLRF PORTB
    CLRF PORTC


    CALL config_timer0 ; llama subrutina del archivo de inclusión
loop
    MOVLW b'01000101' ; <7,6> Fosc / 8 <5:3> CHO, <2> GO/_DONE <0> ADON
    MOVWF ADCON0
    BTFSC ADCON0,GO  ; Revisar hasta que termine la conversión
    GOTO $-1
    MOVF ADRESH,W   ; Mover el resultado (parte alta) al acumulador
    MOVWF PORTD      ; Mostrar en el PORTD
 
    ; PORCENTAJES PARA MOSTRAR EN EL DISPLAY
    
    ; Porcentaje -> 0 = BInario -> 00000000 00000001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000000' ; Comparar el valor del puerto D con el número 00000000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_0    ; Mostrar el Porcentaje 0
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000001' ; Comparar el valor del puerto D con el número 00000001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_0    ; Mostrar el Porcentaje 0
    
    ; Porcentaje -> 1 = BInario -> 00000010 00000011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000010' ; Comparar el valor del puerto D con el número 00000010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_1    ; Mostrar el Porcentaje 1
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000011' ; Comparar el valor del puerto D con el número 00000011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_1    ; Mostrar el Porcentaje 1
    
   
    ; Porcentaje -> 2 = BInario -> 00000100 00000101 00000110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000100' ; Comparar el valor del puerto D con el número 00000100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_2    ; Mostrar el Porcentaje 2
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000101' ; Comparar el valor del puerto D con el número 00000101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_2    ; Mostrar el Porcentaje 2
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000110' ; Comparar el valor del puerto D con el número 00000110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_2    ; Mostrar el Porcentaje 2

    ; Porcentaje -> 3 = BInario -> 00000111 00001000 00001001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00000111' ; Comparar el valor del puerto D con el número 00000111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_3    ; Mostrar el Porcentaje 3
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001000' ; Comparar el valor del puerto D con el número 00001000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_3    ; Mostrar el Porcentaje 3
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001001' ; Comparar el valor del puerto D con el número 00001001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_3    ; Mostrar el Porcentaje 3
    
    ; Porcentaje -> 4 = BInario -> 00001010 00001011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001010' ; Comparar el valor del puerto D con el número 00001010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_4    ; Mostrar el Porcentaje 4
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001011' ; Comparar el valor del puerto D con el número 00001011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_4    ; Mostrar el Porcentaje 4
    
    ; Porcentaje -> 5 = BInario -> 00001100 00001101 00001110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001100' ; Comparar el valor del puerto D con el número 00001100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_5    ; Mostrar el Porcentaje 5
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001101' ; Comparar el valor del puerto D con el número 00001101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_5    ; Mostrar el Porcentaje 5
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001110' ; Comparar el valor del puerto D con el número 00001110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_5    ; Mostrar el Porcentaje 5
    
    ; Porcentaje -> 6 = BInario -> 00001111 00010000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00001111' ; Comparar el valor del puerto D con el número 00001111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_6    ; Mostrar el Porcentaje 6
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010000' ; Comparar el valor del puerto D con el número 00010000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_6    ; Mostrar el Porcentaje 6
    
    ; Porcentaje -> 7 = BInario -> 00010001 00010010 00010011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010001' ; Comparar el valor del puerto D con el número 00010001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_7    ; Mostrar el Porcentaje 7
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010010' ; Comparar el valor del puerto D con el número 00010010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_7    ; Mostrar el Porcentaje 7
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010011' ; Comparar el valor del puerto D con el número 00010011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_7    ; Mostrar el Porcentaje 7
    
    ; Porcentaje -> 8 = BInario -> 00010100 00010101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010100' ; Comparar el valor del puerto D con el número 00010100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_8    ; Mostrar el Porcentaje 8
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010101' ; Comparar el valor del puerto D con el número 00010101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_8    ; Mostrar el Porcentaje 8
    
    ; Porcentaje -> 9 = BInario -> 00010110 00010111 00011000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010110' ; Comparar el valor del puerto D con el número 00010110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_9    ; Mostrar el Porcentaje 9
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00010111' ; Comparar el valor del puerto D con el número 00010111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_9    ; Mostrar el Porcentaje 9
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011000' ; Comparar el valor del puerto D con el número 00011000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_9    ; Mostrar el Porcentaje 9
    
    ; Porcentaje -> 10 = BInario -> 00011001 00011010 00011011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011001' ; Comparar el valor del puerto D con el número 00011001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_10    ; Mostrar el Porcentaje 10
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011010' ; Comparar el valor del puerto D con el número 00011010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_10    ; Mostrar el Porcentaje 10
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011011' ; Comparar el valor del puerto D con el número 00011011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_10    ; Mostrar el Porcentaje 10
    
    ; Porcentaje -> 11 = BInario -> 00011100 00011101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011100' ; Comparar el valor del puerto D con el número 00011100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_11    ; Mostrar el Porcentaje 11
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011101' ; Comparar el valor del puerto D con el número 00011101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_11    ; Mostrar el Porcentaje 11
    
    ; Porcentaje -> 12 = BInario -> 00011110 00011111 00100000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011110' ; Comparar el valor del puerto D con el número 00011110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_12    ; Mostrar el Porcentaje 12
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00011111' ; Comparar el valor del puerto D con el número 00011111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_12    ; Mostrar el Porcentaje 12
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100000' ; Comparar el valor del puerto D con el número 00100000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_12    ; Mostrar el Porcentaje 12
    
    ; Porcentaje -> 13 = BInario -> 00100001 00100010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100001' ; Comparar el valor del puerto D con el número 00100001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_13    ; Mostrar el Porcentaje 13
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100010' ; Comparar el valor del puerto D con el número 00100010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_13    ; Mostrar el Porcentaje 13
    
    ; Porcentaje -> 14 = BInario -> 00100011 00100100 00100101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100011' ; Comparar el valor del puerto D con el número 00100011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_14    ; Mostrar el Porcentaje 14
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100100' ; Comparar el valor del puerto D con el número 00100100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_14    ; Mostrar el Porcentaje 14
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100101' ; Comparar el valor del puerto D con el número 00100101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_14    ; Mostrar el Porcentaje 14
    
    ; Porcentaje -> 15 = BInario -> 00100110 00100111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100110' ; Comparar el valor del puerto D con el número 00100110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_15    ; Mostrar el Porcentaje 15
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00100111' ; Comparar el valor del puerto D con el número 00100111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_15    ; Mostrar el Porcentaje 15
    
    ; Porcentaje -> 16 = BInario -> 00101000 00101001 00101010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101000' ; Comparar el valor del puerto D con el número 00101000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_16    ; Mostrar el Porcentaje 16
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101001' ; Comparar el valor del puerto D con el número 00101001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_16    ; Mostrar el Porcentaje 16
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101010' ; Comparar el valor del puerto D con el número 00101010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_16    ; Mostrar el Porcentaje 16
    
    ; Porcentaje -> 17 = BInario -> 00101011 00101100 00101101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101011' ; Comparar el valor del puerto D con el número 00101011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_17    ; Mostrar el Porcentaje 17
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101100' ; Comparar el valor del puerto D con el número 00101100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_17    ; Mostrar el Porcentaje 17
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101101' ; Comparar el valor del puerto D con el número 00101101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_17    ; Mostrar el Porcentaje 17
    
    ; Porcentaje -> 18 = BInario -> 00101110 00101111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101110' ; Comparar el valor del puerto D con el número 00101110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_18    ; Mostrar el Porcentaje 18
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00101111' ; Comparar el valor del puerto D con el número 00101111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_18    ; Mostrar el Porcentaje 18
    
    ; Porcentaje -> 19 = BInario -> 00110000 00110001 00110010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110000' ; Comparar el valor del puerto D con el número 00110000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_19    ; Mostrar el Porcentaje 19
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110001' ; Comparar el valor del puerto D con el número 00110001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_19    ; Mostrar el Porcentaje 19
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110010' ; Comparar el valor del puerto D con el número 00110010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_19    ; Mostrar el Porcentaje 19
    
    ; Porcentaje -> 20 = BInario -> 00110011 00110100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110011' ; Comparar el valor del puerto D con el número 00110011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_20    ; Mostrar el Porcentaje 20
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110100' ; Comparar el valor del puerto D con el número 00110100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_20    ; Mostrar el Porcentaje 20
    
    ; Porcentaje -> 21 = BInario -> 00110101 00110110 00110111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110101' ; Comparar el valor del puerto D con el número 00110101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_21    ; Mostrar el Porcentaje 21
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110110' ; Comparar el valor del puerto D con el número 00110110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_21    ; Mostrar el Porcentaje 21
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00110111' ; Comparar el valor del puerto D con el número 00110111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_21    ; Mostrar el Porcentaje 21
    
    ; Porcentaje -> 22 = BInario -> 00111000 00111001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111000' ; Comparar el valor del puerto D con el número 00111000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_22    ; Mostrar el Porcentaje 22
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111001' ; Comparar el valor del puerto D con el número 00111001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_22    ; Mostrar el Porcentaje 22
    
    ; Porcentaje -> 23 = BInario -> 00111010 00111011 00111100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111010' ; Comparar el valor del puerto D con el número 00111010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_23    ; Mostrar el Porcentaje 23
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111011' ; Comparar el valor del puerto D con el número 00111011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_23    ; Mostrar el Porcentaje 23
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111100' ; Comparar el valor del puerto D con el número 00111100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_23    ; Mostrar el Porcentaje 23
    
    ; Porcentaje -> 24 = BInario -> 00111101 00111110 00111111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111101' ; Comparar el valor del puerto D con el número 00111101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_24    ; Mostrar el Porcentaje 24
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111110' ; Comparar el valor del puerto D con el número 00111110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_24    ; Mostrar el Porcentaje 24
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'00111111' ; Comparar el valor del puerto D con el número 00111111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_24    ; Mostrar el Porcentaje 24
    
    ; Porcentaje -> 25 = BInario -> 01000000 01000001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000000' ; Comparar el valor del puerto D con el número 01000000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_25    ; Mostrar el Porcentaje 25
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000001' ; Comparar el valor del puerto D con el número 01000001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_25    ; Mostrar el Porcentaje 25
    
    ; Porcentaje -> 26 = BInario -> 01000010 01000011 01000100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000010' ; Comparar el valor del puerto D con el número 01000010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_26    ; Mostrar el Porcentaje 26
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000011' ; Comparar el valor del puerto D con el número 01000011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_26    ; Mostrar el Porcentaje 26
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000100' ; Comparar el valor del puerto D con el número 01000100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_26    ; Mostrar el Porcentaje 26 
    
    ; Porcentaje -> 27 = BInario -> 01000101 01000110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000101' ; Comparar el valor del puerto D con el número 01000101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_27    ; Mostrar el Porcentaje 27
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000110' ; Comparar el valor del puerto D con el número 01000110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_27    ; Mostrar el Porcentaje 27
    
    ; Porcentaje -> 28 = BInario -> 01000111 01001000 01001001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01000111' ; Comparar el valor del puerto D con el número 01000111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_28    ; Mostrar el Porcentaje 28
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001000' ; Comparar el valor del puerto D con el número 01001000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_28    ; Mostrar el Porcentaje 28
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001001' ; Comparar el valor del puerto D con el número 01001001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_28    ; Mostrar el Porcentaje 28 
    
    ; Porcentaje -> 29 = BInario -> 01001010 01001011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001010' ; Comparar el valor del puerto D con el número 01001010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_29    ; Mostrar el Porcentaje 29
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001011' ; Comparar el valor del puerto D con el número 01001011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_29    ; Mostrar el Porcentaje 29
    
    ; Porcentaje -> 30 = BInario -> 01001100 01001101 01001110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001100' ; Comparar el valor del puerto D con el número 01001100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_30    ; Mostrar el Porcentaje 30
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001101' ; Comparar el valor del puerto D con el número 01001101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_30    ; Mostrar el Porcentaje 30
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001110' ; Comparar el valor del puerto D con el número 01001110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_30    ; Mostrar el Porcentaje 30
    
    ; Porcentaje -> 31 = BInario -> 01001111 01010000 01010001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01001111' ; Comparar el valor del puerto D con el número 01001111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_31    ; Mostrar el Porcentaje 31
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010000' ; Comparar el valor del puerto D con el número 01010000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_31    ; Mostrar el Porcentaje 31
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010001' ; Comparar el valor del puerto D con el número 01010001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_31    ; Mostrar el Porcentaje 31
    
    ; Porcentaje -> 32 = BInario -> 01010010 01010011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010010' ; Comparar el valor del puerto D con el número 01010010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_32    ; Mostrar el Porcentaje 32
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010011' ; Comparar el valor del puerto D con el número 01010011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_32    ; Mostrar el Porcentaje 32
    
    ; Porcentaje -> 33 = BInario -> 01010100 01010101 01010110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010100' ; Comparar el valor del puerto D con el número 01010100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_33    ; Mostrar el Porcentaje 33
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010101' ; Comparar el valor del puerto D con el número 01010101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_33    ; Mostrar el Porcentaje 33
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010110' ; Comparar el valor del puerto D con el número 01010110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_33    ; Mostrar el Porcentaje 33
    
    ; Porcentaje -> 34 = BInario -> 01010111 01011000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01010111' ; Comparar el valor del puerto D con el número 01010111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_34    ; Mostrar el Porcentaje 34
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011000' ; Comparar el valor del puerto D con el número 01011000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_34    ; Mostrar el Porcentaje 34
    
    ; Porcentaje -> 35 = BInario -> 01011001 01011010 01011011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011001' ; Comparar el valor del puerto D con el número 01011001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_35    ; Mostrar el Porcentaje 35
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011010' ; Comparar el valor del puerto D con el número 01011010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_35    ; Mostrar el Porcentaje 35
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011011' ; Comparar el valor del puerto D con el número 01011011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_35    ; Mostrar el Porcentaje 35
    
    ; Porcentaje -> 36 = BInario -> 01011100 01011101 01011110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011100' ; Comparar el valor del puerto D con el número 01011100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_36    ; Mostrar el Porcentaje 36
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011101' ; Comparar el valor del puerto D con el número 01011101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_36    ; Mostrar el Porcentaje 36
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011110' ; Comparar el valor del puerto D con el número 01011110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_36    ; Mostrar el Porcentaje 36
    
    ; Porcentaje -> 37 = BInario -> 01011111 01100000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01011111' ; Comparar el valor del puerto D con el número 01011111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_37    ; Mostrar el Porcentaje 37
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100000' ; Comparar el valor del puerto D con el número 01100000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_37    ; Mostrar el Porcentaje 37
    
    ; Porcentaje -> 38 = BInario -> 01100001 01100011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100001' ; Comparar el valor del puerto D con el número 01100001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_38    ; Mostrar el Porcentaje 38
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100010' ; Comparar el valor del puerto D con el número 01100010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_38    ; Mostrar el Porcentaje 38
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100011' ; Comparar el valor del puerto D con el número 01100011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_38    ; Mostrar el Porcentaje 38
    
    ; Porcentaje -> 39 = BInario -> 01100100 01100101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100100' ; Comparar el valor del puerto D con el número 01100100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_39    ; Mostrar el Porcentaje 39
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100101' ; Comparar el valor del puerto D con el número 01100101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_39    ; Mostrar el Porcentaje 39
    
    ; Porcentaje -> 40 = BInario -> 01100110 01100111 01101000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100110' ; Comparar el valor del puerto D con el número 01100110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_40    ; Mostrar el Porcentaje 40
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01100111' ; Comparar el valor del puerto D con el número 01100111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_40    ; Mostrar el Porcentaje 40
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101000' ; Comparar el valor del puerto D con el número 01101000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_40    ; Mostrar el Porcentaje 40 
    
    ; Porcentaje -> 41 = BInario -> 01101001 01101010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101001' ; Comparar el valor del puerto D con el número 01101001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_41    ; Mostrar el Porcentaje 41
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101010' ; Comparar el valor del puerto D con el número 01101010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_41    ; Mostrar el Porcentaje 41
    
    ; Porcentaje -> 42 = BInario -> 01101011 01101100 01101101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101011' ; Comparar el valor del puerto D con el número 01101011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_42    ; Mostrar el Porcentaje 42
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101100' ; Comparar el valor del puerto D con el número 01101100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_42    ; Mostrar el Porcentaje 42
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101101' ; Comparar el valor del puerto D con el número 01101101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_42    ; Mostrar el Porcentaje 42
    
    ; Porcentaje -> 43 = BInario -> 01101110 01101111 01110000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101110' ; Comparar el valor del puerto D con el número 01101110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_43    ; Mostrar el Porcentaje 43
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01101111' ; Comparar el valor del puerto D con el número 01101111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_43    ; Mostrar el Porcentaje 43
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110000' ; Comparar el valor del puerto D con el número 01110000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_43    ; Mostrar el Porcentaje 43
    
    ; Porcentaje -> 44 = BInario -> 01110001 01110010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110001' ; Comparar el valor del puerto D con el número 01110001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_44    ; Mostrar el Porcentaje 44
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110010' ; Comparar el valor del puerto D con el número 01110010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_44    ; Mostrar el Porcentaje 44
    
    ; Porcentaje -> 45 = BInario -> 01110011 00000011 01110101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110011' ; Comparar el valor del puerto D con el número 01110011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_45    ; Mostrar el Porcentaje 45
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110100' ; Comparar el valor del puerto D con el número 01110100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_45    ; Mostrar el Porcentaje 45
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110101' ; Comparar el valor del puerto D con el número 01110101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_45    ; Mostrar el Porcentaje 45
    
    ; Porcentaje -> 46 = BInario -> 01110110 01110111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110110' ; Comparar el valor del puerto D con el número 01110110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_46    ; Mostrar el Porcentaje 46
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01110111' ; Comparar el valor del puerto D con el número 01110111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_46    ; Mostrar el Porcentaje 46
    
    ; Porcentaje -> 47 = BInario -> 01111000 01111001 01111010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111000' ; Comparar el valor del puerto D con el número 01111000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_47    ; Mostrar el Porcentaje 47
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111001' ; Comparar el valor del puerto D con el número 01111001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_47    ; Mostrar el Porcentaje 47
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111010' ; Comparar el valor del puerto D con el número 01111010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_47    ; Mostrar el Porcentaje 47
    
    ; Porcentaje -> 48 = BInario -> 01111011 01111100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111011' ; Comparar el valor del puerto D con el número 01111011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_48    ; Mostrar el Porcentaje 48
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111100' ; Comparar el valor del puerto D con el número 01111100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_48    ; Mostrar el Porcentaje 48
    
    ; Porcentaje -> 49 = BInario -> 01111101 01111110 01111111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111101' ; Comparar el valor del puerto D con el número 01111101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_49    ; Mostrar el Porcentaje 49
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111110' ; Comparar el valor del puerto D con el número 01111110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_49    ; Mostrar el Porcentaje 49
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'01111111' ; Comparar el valor del puerto D con el número 01111111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_49    ; Mostrar el Porcentaje 49
    
    ; Porcentaje -> 50 = BInario -> 10000000 10000001 10000010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000000' ; Comparar el valor del puerto D con el número 10000000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_50    ; Mostrar el Porcentaje 50
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000001' ; Comparar el valor del puerto D con el número 10000001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_50    ; Mostrar el Porcentaje 50
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000010' ; Comparar el valor del puerto D con el número 10000010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_50    ; Mostrar el Porcentaje 50
    
    ; Porcentaje -> 51 = BInario -> 10000011 10000100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000011' ; Comparar el valor del puerto D con el número 10000011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_51    ; Mostrar el Porcentaje 51
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000100' ; Comparar el valor del puerto D con el número 10000100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_51    ; Mostrar el Porcentaje 51
    
    ; Porcentaje -> 52 = BInario -> 10000101 10000110 10000111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000101' ; Comparar el valor del puerto D con el número 10000101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_52    ; Mostrar el Porcentaje 52
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000110' ; Comparar el valor del puerto D con el número 10000110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_52    ; Mostrar el Porcentaje 52
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10000111' ; Comparar el valor del puerto D con el número 10000111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_52    ; Mostrar el Porcentaje 52
    
    ; Porcentaje -> 53 = BInario -> 10001000 10001001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001000' ; Comparar el valor del puerto D con el número 10001000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_53    ; Mostrar el Porcentaje 53
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001001' ; Comparar el valor del puerto D con el número 10001001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_53    ; Mostrar el Porcentaje 53
    
    ; Porcentaje -> 54 = BInario -> 10001010 10001011 10001100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001010' ; Comparar el valor del puerto D con el número 10001010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_54    ; Mostrar el Porcentaje 54
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001011' ; Comparar el valor del puerto D con el número 10001011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_54    ; Mostrar el Porcentaje 54
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001100' ; Comparar el valor del puerto D con el número 10001100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_54    ; Mostrar el Porcentaje 54
    
    ; Porcentaje -> 55 = BInario -> 10001101 10001110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001101' ; Comparar el valor del puerto D con el número 10001101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_55    ; Mostrar el Porcentaje 55
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001110' ; Comparar el valor del puerto D con el número 10001110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_55    ; Mostrar el Porcentaje 55
    
    ; Porcentaje -> 56 = BInario -> 10001111 10010000 10010001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10001111' ; Comparar el valor del puerto D con el número 10001111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_56    ; Mostrar el Porcentaje 56
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010000' ; Comparar el valor del puerto D con el número 10010000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_56    ; Mostrar el Porcentaje 56
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010001' ; Comparar el valor del puerto D con el número 10010001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_56    ; Mostrar el Porcentaje 56
    
    ; Porcentaje -> 57 = BInario -> 10010010 10010011 10010100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010010' ; Comparar el valor del puerto D con el número 10010010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_57    ; Mostrar el Porcentaje 57
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010011' ; Comparar el valor del puerto D con el número 10010011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_57    ; Mostrar el Porcentaje 57
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010100' ; Comparar el valor del puerto D con el número 10010100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_57    ; Mostrar el Porcentaje 57
    
    ; Porcentaje -> 58 = BInario -> 10010101 10010110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010101' ; Comparar el valor del puerto D con el número 10010101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_58    ; Mostrar el Porcentaje 58
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010110' ; Comparar el valor del puerto D con el número 10010110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_58    ; Mostrar el Porcentaje 58
    
    ; Porcentaje -> 59 = BInario -> 10010111 10011000 10011001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10010111' ; Comparar el valor del puerto D con el número 10010111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_59    ; Mostrar el Porcentaje 59
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011000' ; Comparar el valor del puerto D con el número 10011000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_59    ; Mostrar el Porcentaje 59
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011001' ; Comparar el valor del puerto D con el número 10011001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_59    ; Mostrar el Porcentaje 59
    
    ; Porcentaje -> 60 = BInario -> 10011010 10011011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011010' ; Comparar el valor del puerto D con el número 10011010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_60    ; Mostrar el Porcentaje 60
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011011' ; Comparar el valor del puerto D con el número 10011011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_60    ; Mostrar el Porcentaje 60
    
    ; Porcentaje -> 61 = BInario -> 10011100 10011101 10011110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011100' ; Comparar el valor del puerto D con el número 10011100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_61    ; Mostrar el Porcentaje 61
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011101' ; Comparar el valor del puerto D con el número 10011101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_61    ; Mostrar el Porcentaje 61
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011110' ; Comparar el valor del puerto D con el número 10011110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_61    ; Mostrar el Porcentaje 61
    
    ; Porcentaje -> 62 = BInario -> 10011111 10100000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10011111' ; Comparar el valor del puerto D con el número 10011111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_62    ; Mostrar el Porcentaje 62
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100000' ; Comparar el valor del puerto D con el número 10100000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_62    ; Mostrar el Porcentaje 62
    
    ; Porcentaje -> 63 = BInario -> 10100001 10100010 10100011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100001' ; Comparar el valor del puerto D con el número 10100001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_63    ; Mostrar el Porcentaje 63
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100010' ; Comparar el valor del puerto D con el número 10100010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_63    ; Mostrar el Porcentaje 63
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100011' ; Comparar el valor del puerto D con el número 10100011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_63    ; Mostrar el Porcentaje 63
    
    ; Porcentaje -> 64 = BInario -> 10100100 10100101 10100110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100100' ; Comparar el valor del puerto D con el número 10100100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_64    ; Mostrar el Porcentaje 64
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100101' ; Comparar el valor del puerto D con el número 10100101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_64    ; Mostrar el Porcentaje 64
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100110' ; Comparar el valor del puerto D con el número 10100110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_64    ; Mostrar el Porcentaje 64
    
    ; Porcentaje -> 65 = BInario -> 10100111 10101000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10100111' ; Comparar el valor del puerto D con el número 10100111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_65    ; Mostrar el Porcentaje 65
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101000' ; Comparar el valor del puerto D con el número 10101000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_65    ; Mostrar el Porcentaje 65
    
    ; Porcentaje -> 66 = BInario -> 10101001 10101010 10101011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101001' ; Comparar el valor del puerto D con el número 10101001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_66    ; Mostrar el Porcentaje 66
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101010' ; Comparar el valor del puerto D con el número 10101010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_66    ; Mostrar el Porcentaje 66
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101011' ; Comparar el valor del puerto D con el número 10101011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_66    ; Mostrar el Porcentaje 66
    
    ; Porcentaje -> 67 = BInario -> 10101100 10101101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101100' ; Comparar el valor del puerto D con el número 10101100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_67    ; Mostrar el Porcentaje 67
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101101' ; Comparar el valor del puerto D con el número 10101101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_67    ; Mostrar el Porcentaje 67
    
    ; Porcentaje -> 68 = BInario -> 10101110 10101111 10110000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101110' ; Comparar el valor del puerto D con el número 10101110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_68    ; Mostrar el Porcentaje 68
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10101111' ; Comparar el valor del puerto D con el número 10101111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_68    ; Mostrar el Porcentaje 68
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110000' ; Comparar el valor del puerto D con el número 10110000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_68    ; Mostrar el Porcentaje 68
    
    ; Porcentaje -> 69 = BInario -> 10110001 10110010 10110011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110001' ; Comparar el valor del puerto D con el número 10110001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_69    ; Mostrar el Porcentaje 69
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110010' ; Comparar el valor del puerto D con el número 10110010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_69    ; Mostrar el Porcentaje 69
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110011' ; Comparar el valor del puerto D con el número 10110011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_69    ; Mostrar el Porcentaje 69
    
    ; Porcentaje -> 70 = BInario -> 10110100 10110101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110100' ; Comparar el valor del puerto D con el número 10110100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_70    ; Mostrar el Porcentaje 70
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110101' ; Comparar el valor del puerto D con el número 10110101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_70    ; Mostrar el Porcentaje 70
    
    ; Porcentaje -> 71 = BInario -> 10110110 10110111 10111000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110110' ; Comparar el valor del puerto D con el número 10110110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_71    ; Mostrar el Porcentaje 71
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10110111' ; Comparar el valor del puerto D con el número 10110111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_71    ; Mostrar el Porcentaje 71
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111000' ; Comparar el valor del puerto D con el número 10111000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_71    ; Mostrar el Porcentaje 71 
    
    ; Porcentaje -> 72 = BInario -> 10111001 10111010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111001' ; Comparar el valor del puerto D con el número 10111001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_72    ; Mostrar el Porcentaje 72
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111010' ; Comparar el valor del puerto D con el número 10111010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_72    ; Mostrar el Porcentaje 72
    
    ; Porcentaje -> 73 = BInario -> 10111011 10111101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111011' ; Comparar el valor del puerto D con el número 10111011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_73    ; Mostrar el Porcentaje 73
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111100' ; Comparar el valor del puerto D con el número 10111100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_73    ; Mostrar el Porcentaje 73
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111101' ; Comparar el valor del puerto D con el número 10111101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_73    ; Mostrar el Porcentaje 73
    
    ; Porcentaje -> 74 = BInario -> 10111110 10111111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111110' ; Comparar el valor del puerto D con el número 10111110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_74    ; Mostrar el Porcentaje 74
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'10111111' ; Comparar el valor del puerto D con el número 10111111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_74    ; Mostrar el Porcentaje 74
    
    ; Porcentaje -> 75 = BInario -> 11000000 11000001 11000010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000000' ; Comparar el valor del puerto D con el número 11000000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_75    ; Mostrar el Porcentaje 75
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000001' ; Comparar el valor del puerto D con el número 11000001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_75    ; Mostrar el Porcentaje 75
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000010' ; Comparar el valor del puerto D con el número 11000010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_75    ; Mostrar el Porcentaje 75
    
    ; Porcentaje -> 76 = BInario -> 11000011 11000100 11000101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000011' ; Comparar el valor del puerto D con el número 11000011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_76    ; Mostrar el Porcentaje 76
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000100' ; Comparar el valor del puerto D con el número 11000100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_76    ; Mostrar el Porcentaje 76
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000101' ; Comparar el valor del puerto D con el número 11000101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_76    ; Mostrar el Porcentaje 76
    
    ; Porcentaje -> 77 = BInario -> 11000110 11000111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000110' ; Comparar el valor del puerto D con el número 11000110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_77    ; Mostrar el Porcentaje 77
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11000111' ; Comparar el valor del puerto D con el número 11000111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_77    ; Mostrar el Porcentaje 77
    
    ; Porcentaje -> 78 = BInario -> 11001000 11001001 11001010
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001000' ; Comparar el valor del puerto D con el número 11001000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_78    ; Mostrar el Porcentaje 78
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001001' ; Comparar el valor del puerto D con el número 11001001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_78    ; Mostrar el Porcentaje 78
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001010' ; Comparar el valor del puerto D con el número 11001010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_78    ; Mostrar el Porcentaje 78
    
    ; Porcentaje -> 79 = BInario -> 11001011 11001100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001011' ; Comparar el valor del puerto D con el número 11001011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_79    ; Mostrar el Porcentaje 79
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001100' ; Comparar el valor del puerto D con el número 11001100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_79    ; Mostrar el Porcentaje 79
    
    ; Porcentaje -> 80 = BInario -> 11001101 11001110 11001111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001101' ; Comparar el valor del puerto D con el número 11001101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_80    ; Mostrar el Porcentaje 80
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001110' ; Comparar el valor del puerto D con el número 11001110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_80    ; Mostrar el Porcentaje 80
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11001111' ; Comparar el valor del puerto D con el número 11001111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_80    ; Mostrar el Porcentaje 80
    
    ; Porcentaje -> 81 = BInario -> 11010000 11010001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010000' ; Comparar el valor del puerto D con el número 11010000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_81    ; Mostrar el Porcentaje 81
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010001' ; Comparar el valor del puerto D con el número 11010001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_81    ; Mostrar el Porcentaje 81
    
    ; Porcentaje -> 82 = BInario -> 11010010 11010011 11010100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010010' ; Comparar el valor del puerto D con el número 11010010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_82    ; Mostrar el Porcentaje 82
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010011' ; Comparar el valor del puerto D con el número 11010011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_82    ; Mostrar el Porcentaje 82
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010100' ; Comparar el valor del puerto D con el número 11010100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_82    ; Mostrar el Porcentaje 82
    
    ; Porcentaje -> 83 = BInario -> 11010101 11010110 11010111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010101' ; Comparar el valor del puerto D con el número 11010101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_83    ; Mostrar el Porcentaje 83
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010110' ; Comparar el valor del puerto D con el número 11010110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_83    ; Mostrar el Porcentaje 83
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11010111' ; Comparar el valor del puerto D con el número 11010111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_83    ; Mostrar el Porcentaje 83
    
    ; Porcentaje -> 84 = BInario -> 11011000 11011001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011000' ; Comparar el valor del puerto D con el número 11011000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_84    ; Mostrar el Porcentaje 84
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011001' ; Comparar el valor del puerto D con el número 11011001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_84    ; Mostrar el Porcentaje 84
    
    ; Porcentaje -> 85 = BInario -> 11011010 11011011 11011100
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011010' ; Comparar el valor del puerto D con el número 11011010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_85    ; Mostrar el Porcentaje 85
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011011' ; Comparar el valor del puerto D con el número 11011011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_85    ; Mostrar el Porcentaje 85
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011100' ; Comparar el valor del puerto D con el número 11011100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_85    ; Mostrar el Porcentaje 85 
    
    ; Porcentaje -> 86 = BInario -> 11011101 11011110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011101' ; Comparar el valor del puerto D con el número 11011101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_86    ; Mostrar el Porcentaje 86
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011110' ; Comparar el valor del puerto D con el número 11011110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_86    ; Mostrar el Porcentaje 86
    
    ; Porcentaje -> 87 = BInario -> 11011111 11100000 11100001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11011111' ; Comparar el valor del puerto D con el número 11011111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_87    ; Mostrar el Porcentaje 87
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100000' ; Comparar el valor del puerto D con el número 11100000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_87    ; Mostrar el Porcentaje 87
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100001' ; Comparar el valor del puerto D con el número 11100001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_87    ; Mostrar el Porcentaje 87
    
    ; Porcentaje -> 88 = BInario -> 11100010 11100011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100010' ; Comparar el valor del puerto D con el número 11100010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_88    ; Mostrar el Porcentaje 88
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100011' ; Comparar el valor del puerto D con el número 11100011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_88    ; Mostrar el Porcentaje 88
    
    ; Porcentaje -> 89 = BInario -> 11100100 11100101 11100110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100100' ; Comparar el valor del puerto D con el número 11100100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_89    ; Mostrar el Porcentaje 89
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100101' ; Comparar el valor del puerto D con el número 11100101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_89    ; Mostrar el Porcentaje 89
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100110' ; Comparar el valor del puerto D con el número 11100110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_89    ; Mostrar el Porcentaje 89
    
    ; Porcentaje -> 90 = BInario -> 11100111 11101000 11101001
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11100111' ; Comparar el valor del puerto D con el número 11100111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_90    ; Mostrar el Porcentaje 90
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101000' ; Comparar el valor del puerto D con el número 11101000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_90    ; Mostrar el Porcentaje 90
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101001' ; Comparar el valor del puerto D con el número 11101001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_90    ; Mostrar el Porcentaje 90 
    
    ; Porcentaje -> 91 = BInario -> 11101010 11101011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101010' ; Comparar el valor del puerto D con el número 11101010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_91    ; Mostrar el Porcentaje 91
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101011' ; Comparar el valor del puerto D con el número 11101011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_91    ; Mostrar el Porcentaje 91
    
    ; Porcentaje -> 92 = BInario -> 11101100 11101101 11101110
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101100' ; Comparar el valor del puerto D con el número 11101100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_92    ; Mostrar el Porcentaje 92
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101101' ; Comparar el valor del puerto D con el número 11101101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_92    ; Mostrar el Porcentaje 92
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101110' ; Comparar el valor del puerto D con el número 11101110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_92    ; Mostrar el Porcentaje 92
    
    ; Porcentaje -> 93 = BInario -> 11101111 11110000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11101111' ; Comparar el valor del puerto D con el número 11101111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_93    ; Mostrar el Porcentaje 93
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110000' ; Comparar el valor del puerto D con el número 11110000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_93    ; Mostrar el Porcentaje 93
    
    ; Porcentaje -> 94 = BInario -> 11110001 11110010 11110011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110001' ; Comparar el valor del puerto D con el número 11110001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_94    ; Mostrar el Porcentaje 94
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110010' ; Comparar el valor del puerto D con el número 11110010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_94    ; Mostrar el Porcentaje 94
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110011' ; Comparar el valor del puerto D con el número 11110011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_94    ; Mostrar el Porcentaje 94
    
    ; Porcentaje -> 95 = BInario -> 11110100 11110101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110100' ; Comparar el valor del puerto D con el número 11110100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_95    ; Mostrar el Porcentaje 95
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110101' ; Comparar el valor del puerto D con el número 11110101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_95    ; Mostrar el Porcentaje 95
    
    ; Porcentaje -> 96 = BInario -> 11110110 11110111 11111000
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110110' ; Comparar el valor del puerto D con el número 11110110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_96    ; Mostrar el Porcentaje 96
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11110111' ; Comparar el valor del puerto D con el número 11110111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_96    ; Mostrar el Porcentaje 96
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111000' ; Comparar el valor del puerto D con el número 11111000
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_96    ; Mostrar el Porcentaje 96
    
    ; Porcentaje -> 97 = BInario -> 11111001 11111010 11111011
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111001' ; Comparar el valor del puerto D con el número 11111001
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_97    ; Mostrar el Porcentaje 97
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111010' ; Comparar el valor del puerto D con el número 11111010
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_97    ; Mostrar el Porcentaje 97
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111011' ; Comparar el valor del puerto D con el número 11111011
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_97    ; Mostrar el Porcentaje 97
    
    ; Porcentaje -> 98 = BInario -> 11111100 11111101
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111100' ; Comparar el valor del puerto D con el número 11111100
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_98    ; Mostrar el Porcentaje 98
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111101' ; Comparar el valor del puerto D con el número 11111101
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_98    ; Mostrar el Porcentaje 98
    
    ; Porcentaje -> 99 = BInario -> 11111110 11111111
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111110' ; Comparar el valor del puerto D con el número 11111110
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_99    ; Mostrar el Porcentaje 99
    MOVF PORTD, W     ; Leer el valor del Puerto D
    XORLW b'11111111' ; Comparar el valor del puerto D con el número 11111111
    BTFSC STATUS, Z   ; Saltar si el resultado es cero (son iguales)
    GOTO Porcentaje_99    ; Mostrar el Porcentaje 99
    
    CALL delay_1_s
    GOTO loop
    
    ; Mostrar el porcentaje (0-99) de cada numero binario (0-255) en los displays
    ; CONFIGURACION DE LOS LEDS DEL DISPLAY PARA QUE AL ENCENDERSE MUESTREN EL PORCENTAJE 
 
Porcentaje_0
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_1
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_2
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_3
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_4
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
 
Porcentaje_5
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_6
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_7
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_8
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop
    
Porcentaje_9
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111110'
    MOVWF PORTB
    GOTO loop    
    
Porcentaje_10
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
          
Porcentaje_11
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_12
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_13
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_14
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_15
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_16
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_17
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
 
Porcentaje_18
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_19
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_20
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_21
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_22
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_23
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_24
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_25
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_26
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_27
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_28
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_29
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01101101'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_30
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_31
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_32
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_33
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_34
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_35
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_36
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
 
Porcentaje_37
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_38
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_39
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111001'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_40
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_41
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_42
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_43
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_44
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_45
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_46
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_47
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_48
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_49
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'00110011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_50
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_51
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_52
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_53
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_54
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_55
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_56
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_57
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_58
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_59
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_60
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_61
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_62
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 

Porcentaje_63
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_64
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_65
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_66
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_67
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_68
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_69
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01011111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_70
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_71
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_72
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_73
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_74
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_75
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_76
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_77
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_78
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_79
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01110000'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_80
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_81
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_82
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_83
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_84
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_85
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_86
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_87
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_88
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_89
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111111'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_90
    CLRF PORTC
    MOVLW b'01111110'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop 
    
Porcentaje_91
    CLRF PORTC
    MOVLW b'00110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_92
    CLRF PORTC
    MOVLW b'01101101'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
 
Porcentaje_93
    CLRF PORTC
    MOVLW b'01111001'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_94
    CLRF PORTC
    MOVLW b'00110011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_95
    CLRF PORTC
    MOVLW b'01011011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_96
    CLRF PORTC
    MOVLW b'01011111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_97
    CLRF PORTC
    MOVLW b'01110000'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_98
    CLRF PORTC
    MOVLW b'01111111'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
Porcentaje_99
    CLRF PORTC
    MOVLW b'01111011'
    MOVWF PORTC
    
    CLRF PORTB
    MOVLW b'01111011'
    MOVWF PORTB
    GOTO loop     
    
    #include<delays_4MHz.INC> ; archivo con subrutinas de retardo
    END  
    
    