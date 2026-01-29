;  Biblioteca
    CBLOCK
F_aux_retardo_ms
F_aux_retardo_1s
F_aux_retardo_s    
    ENDC
  
config_timer0
    BSF STATUS, RP0
    BCF STATUS, RP1    
    MOVLW b'11000010'
    MOVWF OPTION_REG 
    BCF STATUS, RP0
    RETURN

delay_s    
    MOVWF F_aux_retardo_s
    CALL delay_1_s
    DECFSZ F_aux_retardo_s, F
    GOTO $-2
    RETURN      
    
delay_1_s
    MOVLW .5    
    MOVWF F_aux_retardo_1s
    MOVLW .200  
    CALL delay_ms
    DECFSZ F_aux_retardo_1s, F
    GOTO $-3
    RETURN
        
delay_ms
    MOVWF F_aux_retardo_ms 
    CALL delay_1_ms
    DECFSZ F_aux_retardo_ms, F
    GOTO $-2
    RETURN    
    
delay_1_ms
    MOVLW 0x05 
    NOP 
    NOP 
    NOP 
    NOP 
    NOP 
    NOP 
    MOVWF TMR0  
    BTFSS TMR0, 7 
    GOTO $-1  
    RETURN     








