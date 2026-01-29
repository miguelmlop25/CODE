; Programa para hacer parpadear un LED con base 
; en el tiempo de un contador
    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
    LIST P = 16F877A
    #include <P16F877A.INC>
    
    ORG 0x00
    BCF STATUS, RP0
    BCF STATUS, RP1
    ; inicializa puertos limpiando latches
    CLRF PORTB
    ; banco 1
    BSF STATUS, RP0
    CLRF TRISB ; PTO B salidas b'00000000'
    ; banco 0
    BCF STATUS, RP0 
    BCF PORTB, 0 ; limpia puerto B para comenzar en ceros
    ; bucle principal
loop
    BSF PORTB, 0 
    CALL retardo ; instruccion establecida para llamar al retardo 
    BCF PORTB, 0
    CALL retardo
    GOTO loop    
retardo          ; etiqueta retardo
    MOVLW 0x04
    MOVWF 0x20
    DECFSZ 0x20,1
    GOTO $-1
    RETURN 
    END
    
       
     