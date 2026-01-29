    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
    LIST P = 16F877A
    #include<P16F877A.INC>

    CBLOCK 0x20

    ENDC

    ORG 0x00
    BSF STATUS, RP0
    CLRF TRISD	; PORTD salida
    CLRF TRISB  ; PORTB salida
    MOVLW b'11111111'	; PORTA entrada
    MOVWF TRISA
    MOVLW b'00001110'   
    MOVWF ADCON1
    BCF STATUS, RP0
    CLRF PORTD
    CLRF PORTB
    CALL config_timer0 
    
loopprincipal   
loop
    MOVLW b'01000101' ;<7,6> Fosc / 8 <5:3> CHO, <2> GO/_DONE <0> ADON
    MOVWF ADCON0
    BTFSC ADCON0,GO  ;Revisar hasta que termine la conversión
    GOTO $-1
    MOVF ADRESH,W   ;Mover el resultado (parte alta) al acumulador
    MOVWF PORTD     ;Mostrar en el PORTD
    CALL delay_1_s
    CALL delay_1_s
    CALL delay_1_s  
    MOVLW b'01001101' ;<7,6> Fosc / 8 <5:3> CHO, <2> GO/_DONE <0> ADON
    MOVWF ADCON0
    BTFSC ADCON0,GO  ;Revisar hasta que termine la conversión
    GOTO $-1
    MOVF ADRESH,W   ;Mover el resultado (parte alta) al acumulador
    MOVWF PORTD    ;Mostrar en PORTD
    CALL delay_1_s
    GOTO loop2

loop2
    MOVLW b'01001101' ;<7,6> Fosc / 8 <5:3> CHO, <2> GO/_DONE <0> ADON
    MOVWF ADCON0
    BTFSC ADCON0,GO  ;Revisar hasta que termine la conversión
    GOTO $-1
    MOVF ADRESH,W   ;Mover el resultado (parte alta) al acumulador
    MOVWF PORTB ;Mostrar en PORTB
    CALL delay_1_s
    GOTO loop
    GOTO loopprincipal    
    #include<delays_4MHz.INC> ;archivo con subrutinas de retardo
    END  
    
    