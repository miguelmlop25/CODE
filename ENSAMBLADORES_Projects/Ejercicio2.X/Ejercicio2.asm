    ; CONFIG
    ;__config 0x3F79
    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF

    LIST P = 16F877A 
    #include <P16F877A.INC>
    
    ORG 0x00
    ; seleccionar banco 0  ;00 banco 0, banco 1 01
    BCF STATUS, RP0 ; BCF STATUS, 5
    BCF STATUS, RP1 ; BCF STATUS, 6 

    ; inicializa puertos limpiando latches   
    CLRF PORTA ; Initialize PORTS by b'00000000'
    CLRF PORTC ; limpia ptoC
    
    ; banco 1
    BSF STATUS, RP0 ; Select Bank 1
    ;configura todos los pines de PTOA como entradas digitales
    MOVLW 0x07 ; Configure all pins MOVLW b'0000 0111'
    MOVWF ADCON1 ; as digital inputs                   
 
    ; configura PTOA<3:0> como entradas 
    ; PTOA<5:4> como salidas 
    ; PTO<6,7> no importa, siempre son leídas como cero    
    MOVLW 0xCF ; Value used to 1: input, 0: output   
	    ; b'11001111'
	    ; MOVLW b'00000000'
    MOVWF TRISA ; indica si los puertos funcionan como int o out, Set RA<3:0> as inputs
    CLRF TRISC ; PTO C salidas b'00000000'	
    ; MOVLW 0x00
    ; MOVWF TRISC
	
    BCF STATUS, RP0 ; banco 0
    BCF PORTC, 0 ; limpia puerto C para comenzar en ceros 	
 
    ; bucle principal infinito
loop
	; loop es solamente una etiqueta que le dice al ensamblador
	; en qué dirreción debe regresar luego de un salto 
    BTFSC PORTA, 0  ; bit test file skip if clear 
    BSF PORTC, 0
    BTFSS PORTA, 0 ; bit test file skip if set  
    BCF PORTC, 0
	
    GOTO loop ; salto incondicional a la dirección de la etiqueta  
    END 
    
    