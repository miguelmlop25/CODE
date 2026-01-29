    ; CONFIG
    ;__config 0x3F79
    __CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF ; se configura todo esto

    LIST P = 16F877A ; se establece que se va a utilizar todas las registros y variables del PIC16F877A
    #include <P16F877A.INC> ; se agrega la librería de instrucciones
    
    ORG 0x00 ; se inicia en la dirección 0
    ; seleccionar banco 0  ;00 banco 0, banco 1 01
    BCF STATUS, RP0 ; BCF (BIT CLEAR FILE/LIMPIAR UN BIT DE REGISTRO) STATUS, 5
    BCF STATUS, RP1 ; BCF STATUS, 6 

    ; inicializa puertos limpiando latches   
    CLRF PORTA ; CLRF (CLEAR REGISTER FILE/LIMPIAR REGISTRO DE ARCHIVOS) Initialize PORTS by b'00000000'
    CLRF PORTB ; limpia ptoB
    
    ; banco 1
    BSF STATUS, RP0 ; BSF (BIT SET FILE/ESTABLECER BIT DE REGISTRO) Select Bank 1
    ;configura todos los pines de PTOA como entradas digitales
    MOVLW 0x07 ; MOVLW (MOVE LITERAL TO WREG/MUEVE UNA LITERAL AL REGISTRO W) Configura todos los pines MOVLW b'0000 0111'
    MOVWF ADCON1 ; MOVWF (MOVE WREG TO FILE/MOVER REGISTRO W A ARCHIVO) como entrada digital                   
 
    ; configura PTOA<3:0> como entradas 
    ; PTOA<5:4> como salidas 
    ; PTO<6,7> no importa, siempre son leídas como cero    
    MOVLW 0xCF ; Value used to 1: input, 0: output   
	    ; b'11001111'
	    ; MOVLW b'00000000'
    MOVWF TRISA ; indica si los puertos funcionan como int o out, Set RA<3:0> como entradas 
    CLRF TRISB ; PTO B salidas b'00000000'	
    ; MOVLW 0x00
    ; MOVWF TRISB
	
    BCF STATUS, RP0 ; banco 0
    BCF PORTB, 0 ; limpia puerto B para comenzar en ceros 	
 
    ; PROGRAMA PRINCIPAL
    ; bucle principal infinito
loop ; no es una instrucción es una etiqueta
	; loop es solamente una etiqueta que le dice al ensamblador
	; en qué dirreción debe regresar luego de un salto 
    BTFSC PORTA, 0  ; bit test file skip if clear (prueba un bit de registro y si es 0 lo salta)
    BSF PORTB, 0
    BTFSS PORTA, 0 ; bit test file skip if set (si es un 1 va ejecutar BSF) 
    BCF PORTB, 0
	
    GOTO loop ; salto incondicional a la dirección de la etiqueta  
    END 