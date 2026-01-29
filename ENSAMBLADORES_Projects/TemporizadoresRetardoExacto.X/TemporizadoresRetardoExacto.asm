    ; Temporizadores
    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
    LIST P = 16F877A
    #include <P16F877A.INC>
    
    ORG 0x00
    BSF STATUS, RP0 ; banco1 
    MOVLW b'11000010'
    MOVWF OPTION_REG ; origen del TMR0 internal clock, PS -> TMR0, PS = 8
    CLRF TRISB
    BCF STATUS, RP0 ; banco 0
    CLRF PORTB
loop
    BSF PORTB, 0 
    CALL delay_1_ms  ; 2 us
    BCF PORTB, 0 
    CALL delay_1_ms    
    GOTO loop    
    
delay_1_ms
    ;CLRF TMR0 ; TMR0 comienza en cero
    MOVLW 0x05 ; 1 us       ; 5-128= 123   123x8(PREESCALADOR=010) = 984+6(NOP) = 990+10 = 1000 us
    NOP ; 1 us
    NOP ; 1 us
    NOP ; 1 us
    NOP ; 1 us
    NOP ; 1 us
    NOP ; 1 us
    MOVWF TMR0  ; 1 us
    BTFSS TMR0, 7 ; 1000 0000 = 128     ; 2 us
    GOTO $-1  ; 2 us
    RETURN    ; 2 us 
    END
    
    
    
    