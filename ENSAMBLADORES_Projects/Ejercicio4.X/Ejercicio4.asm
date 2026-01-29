; CONFIG
;__config 0x3F79
__CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF

LIST P = 16F877A 
#include <P16F877A.INC>

ORG 0x00
; seleccionar banco ; 00 banco 0, banco 1 01
BCF STATUS, RP0 ; BCF STATUS, 5
BCF STATUS, RP1 ; BCF STATUS, 6 

; inicializa puertos limpiando latches   
CLRF PORTA ; Initializar PORTA by b'00000000'
CLRF PORTB ; Initializar PORTB by b'00000000'
CLRF PORTC ; Initializar PORTC by b'00000000'

; banco 1
BSF STATUS, RP0 ; Select Bank 1
; configura todos los pines como entradas digitales
MOVLW 0x00 
MOVWF ADCON1                 
 
; configura los puertos para tener 8 entradas y 8 salidas
; configuracion de TRISA, TRISB, TRISC
MOVLW 0x3F  
MOVWF TRISA ; establecer TRISA para configurar PORTA
MOVLW 0x00  
MOVWF TRISB ; establecer TRISB para configurar PORTB
MOVLW 0x03 
MOVWF TRISC ; establecer TRISC para cinfigurar PORTC

BCF STATUS, RP0 ; banco 0
BCF PORTB, 0 ; limpia puerto B para comenzar en ceros, este es el puerto de salida 

; bucle principal infinito
loop
	; loop es solamente una etiqueta que le dice al ensamblador
	; en qué dirección debe regresar luego de un salto 
	BTFSC PORTA, 0  ; bit test file skip if clear 
	BSF PORTB, 0
	BTFSS PORTA, 0 ; bit test file skip if set  
	BCF PORTB, 0
	
	BTFSC PORTA, 1  ; bit test file skip if clear 
	BSF PORTB, 1
	BTFSS PORTA, 1 ; bit test file skip if set  
	BCF PORTB, 1
	
	BTFSC PORTA, 2  ; bit test file skip if clear 
	BSF PORTB, 2
	BTFSS PORTA, 2 ; bit test file skip if set  
	BCF PORTB, 2
	
	BTFSC PORTA, 3  ; bit test file skip if clear 
	BSF PORTB, 3
	BTFSS PORTA, 3 ; bit test file skip if set  
	BCF PORTB, 3
	
	BTFSC PORTA, 4  ; bit test file skip if clear 
	BSF PORTB, 4
	BTFSS PORTA, 4 ; bit test file skip if set  
	BCF PORTB, 4
	
	BTFSC PORTA, 5  ; bit test file skip if clear 
	BSF PORTB, 5
	BTFSS PORTA, 5 ; bit test file skip if set  
	BCF PORTB, 5
	
	BTFSC PORTC, 0  ; bit test file skip if clear 
	BSF PORTB, 6
	BTFSS PORTC, 0 ; bit test file skip if set  
	BCF PORTB, 6
	
	BTFSC PORTC, 1  ; bit test file skip if clear 
	BSF PORTB, 7
	BTFSS PORTC, 1 ; bit test file skip if set  
	BCF PORTB, 7
	
	GOTO loop ; salto incondicional a la dirección de la etiqueta  
END