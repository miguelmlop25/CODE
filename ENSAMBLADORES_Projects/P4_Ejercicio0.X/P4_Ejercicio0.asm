    ; Este programa hace parpadear un LED
    ; conectado a un pin del PTOB
    
    ; CONFIG 
    ;__config 0x3F79
    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF

    LIST P = 16F877A
    #include <P16F877A.INC>
    
    ORG 0x00
    ; selecciona banco 0
    BCF STATUS, RP0
    BCF STATUS, RP1
    ; inicializa puertos limpiando latches
    CLRF PORTB
    ; banco 1
    BSF STATUS, RP0
    CLRF TRISB ; PTO B salidas b'00000000'
    
    BCF STATUS, RP0 ; banco 0
    BCF PORTB, 0 ; limpia puerto B para comenzar en ceros
loop
    BSF PORTB, 0 ; 1 us
    BCF PORTB, 0 ; 1 us
    GOTO loop    ; 2 us
    END
    
    
    
    
    
    