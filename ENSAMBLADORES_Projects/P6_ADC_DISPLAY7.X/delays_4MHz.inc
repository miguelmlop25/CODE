;  Biblioteca (archivos include) con retardos
    CBLOCK
F_aux_retardo_ms
F_aux_retardo_1s
F_aux_retardo_s    
    ENDC
  
config_timer0
    BSF STATUS, RP0
    BCF STATUS, RP1    
    MOVLW b'11000010'
    MOVWF OPTION_REG ; origen del TMR0 internal clock, PS -> TMR0, PS = 8
    BCF STATUS, RP0
    RETURN

    
    ; rutina que indica "x" segundos
delay_s    
    MOVWF F_aux_retardo_s
    CALL delay_1_s
    DECFSZ F_aux_retardo_s, F
    GOTO $-2
    RETURN      
    
delay_1_s
    MOVLW .5    ; voy a mandar llamar 5 veces a delay_ms (5x200), para tener 1 segundo = 1000 ms
    MOVWF F_aux_retardo_1s
    MOVLW .200  ; voy a cargar un retardo de 200 ms, en mi subrutina delay_ms
    CALL delay_ms
    DECFSZ F_aux_retardo_1s, F
    GOTO $-3
    RETURN
        
    ; rutina que indica "x" milisegundos
delay_ms
    MOVWF F_aux_retardo_ms ; contiene el número de ms de retardo
    CALL delay_1_ms
    DECFSZ F_aux_retardo_ms, F
    GOTO $-2
    RETURN    
    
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





