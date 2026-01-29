    ; Temporizadores
    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
    LIST P = 16F877A
    #include <P16F877A.INC>
    
    CBLOCK 0x20
    ; solo se debe declarar aqui la direccion (0x20)
    ; no es necesario poner algo aqui
    ; lo que va aqui ya se puso en el archivo include
    ENDC
    
    ORG 0x00
    BSF STATUS, RP0 ; banco1 
    CLRF TRISB
    BCF STATUS, RP0 ; banco 0
    CLRF PORTB
    CALL config_timer0
    
loop
    BSF PORTB, 0 
    MOVLW .2
    CALL delay_s
    BCF PORTB, 0 
    MOVLW .1        
    CALL delay_s
    GOTO loop    
    
    ; El include se añade antes de que se termine el programa, NO al inicio, sino antes
    #include<delays_4MHz.INC>
    END
    
   