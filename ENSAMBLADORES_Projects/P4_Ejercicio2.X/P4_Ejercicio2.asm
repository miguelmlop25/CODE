; Programa para hacer parpadear un LED con base 
; utilizando retardos hasta notar que el led parpadea
    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
    LIST P = 16F877A
    #include <P16F877A.INC>
tiempo EQU 0xFF    
registro_aux EQU 0x20     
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
loop
    BSF PORTB, 0 
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    NOP
    NOP
    BCF PORTB, 0 
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    CALL retardo
    GOTO loop
       
retardo
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1
    GOTO retardo2
     
retardo2 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo3
    
retardo3 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo4    
    
retardo4 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo5    
    
retardo5 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo6
    
retardo6 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo7 
    
retardo7 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo8
    
retardo8 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo9    
    
retardo9
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo10
    
retardo10 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo11
    
retardo11 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo12

retardo12 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo13
    
retardo13 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo14
    
retardo14 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo15
    
retardo15 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo16
    
retardo16 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo17    
    
retardo17 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo18
    
retardo18 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo19
    
retardo19 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo20
    
retardo20 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo21
    
retardo21 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo22

retardo22 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo23
    
retardo23
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo24
    
retardo24 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo25
    
retardo25
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo26    
  
retardo26
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo27
    
retardo27 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo28
    
retardo28 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo29
    
retardo29 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo30
    
retardo30 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo31
    
retardo31 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo32    
    
retardo32 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo33
    
retardo33
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo34
    
retardo34
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo35
    
retardo35 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo36
    
retardo36 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo37
    
retardo37
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo38
    
retardo38 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo39
    
retardo39 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo40
    
retardo40 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo41
    
retardo41 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo42
    
retardo42 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo43
    
retardo43
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo44
    
retardo44
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo45
    
retardo45 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo46     
    
retardo46
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo47
    
retardo47 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo48
    
retardo48 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo49
    
retardo49 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo50
    
retardo50 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo51    
    
retardo51 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo52
    
retardo52 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo53
    
retardo53
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo54
    
retardo54 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo55
    
retardo55 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo56
    
retardo56 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo57
    
retardo57
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo58    
    
retardo58 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo59
 
retardo59 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    GOTO retardo60
    
retardo60 
    MOVLW tiempo
    MOVWF registro_aux
    DECFSZ registro_aux,1
    GOTO $-1  
    
    RETURN 
    END
      
; continuar incluyendo los retardos necesarios,
; continuar desde el retardo 4     
; hasta llegar al retardo 59   
; de la misma forma en la que se agregaron 
; los retardos que se muestran al inicio    
; solo se cambia la etiqueta retardo_(numero de retardo)
    
    
    
    