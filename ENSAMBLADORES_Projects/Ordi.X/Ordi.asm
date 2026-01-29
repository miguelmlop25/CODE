; Configuración de registros y constantes
__CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF

LIST P = 16F877A
#include <p16f877a.inc>

#define RS PORTC,5
#define RW PORTC,6
#define EN PORTC,7
#define LCD_out PORTD

CBLOCK 0x20

ENDC

ORG 0x00

; Inicialización de puertos y periféricos
BSF STATUS, RP1
BCF STATUS, RP0
CLRF TRISC
CLRF TRISD
BCF STATUS, RP0
CLRF PORTD
CLRF PORTC

CALL config_timer0
CALL config_LCD
CALL clean_screen

loop
    CALL send_hola
    CALL delay_s
    CALL shift_text_right ; Nueva subrutina para desplazar el texto hacia la derecha
    CALL delay_s
    CALL clean_screen
    GOTO loop

send_hola
    MOVLW 'T'
    CALL send_letter
    MOVLW 'E'
    CALL send_letter
    MOVLW ' '
    CALL send_letter
    MOVLW 'Q'
    CALL send_letter
    MOVLW 'U'
    CALL send_letter
    MOVLW 'I'
    CALL send_letter
    MOVLW 'E'
    CALL send_letter
    MOVLW 'R'
    CALL send_letter
    MOVLW 'O'
    CALL send_letter
    RETURN
        
send_letter
    BSF RS ; Modo de caracteres
    BCF RW ; Modo de escritura
    MOVWF LCD_out
    BCF EN ; Ejecutar
    CALL delay_1_ms
    BSF EN
    RETURN
    
clean_screen
    BCF RS ; Modo de comando
    BCF RW ; Modo de escritura
    BSF EN ; Esperar
    MOVLW b'00000001' ; Comando para borrar pantalla
    MOVWF LCD_out
    BCF EN ; Ejecutar
    CALL delay_ms
    BSF EN ; Esperar
    RETURN

shift_text_right
    ; Esta subrutina desplaza el texto hacia la derecha
    BCF RS ; Modo de comando
    BCF RW ; Modo de escritura
    BSF EN ; Esperar
    MOVLW b'00011000' ; Comando para desplazar a la derecha
    MOVWF LCD_out
    BCF EN ; Ejecutar
    CALL delay_1_ms
    BSF EN ; Esperar
    RETURN
      
config_LCD
    ;start inicializacion aprox 35-50 ms
    BCF RS ; command mode
    BCF RW ; write
    BSF EN ; from low to high execute
    MOVLW .50
    CALL delay_ms
    ; end inicializacion aprox 35-50ms
    ; command function set
    ; MOVLW b'00001111' ; prueba blink
 
    MOVLW b'00001100'
    MOVWF LCD_out
    BCF EN ; execute
    CALL delay_1_ms
    BSF EN ; wait
    ;comando display
    MOVLW b'00111000'
    MOVWF LCD_out
    BCF EN ; execute
    CALL delay_1_ms
    BSF EN ; wait
    RETURN
    
     #include<delays_4MHz.inc>
 
 
END