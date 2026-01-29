;biblioteca
    CBLOCK
F_aux_retardo_ms
F_aux_retardo_ls
F_aux_retardo_s
F_aux_retardo_us
    ENDC
  
config_timer0
    BSF STATUS, RP0
    BCF STATUS, RP1
    MOVLW b'11000010'
    MOVLW OPTION_REG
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
    MOVWF F_aux_retardo_ls
    MOVLW .200
    CALL delay_ms
    DECFSZ F_aux_retardo_ls, F
    GOTO $-3
    RETURN
    
delay_ms
    MOVWF F_aux_retardo_ms ; contiene el numero de ms de retardo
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
    
delay_1_us1
    MOVLW .1 
    MOVWF F_aux_retardo_us
    CALL $+1
    NOP
    NOP
    NOP
    DECFSZ F_aux_retardo_us, F
    GOTO $-4
    RETURN
delay_1_us
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1
    CALL delay_1_us1