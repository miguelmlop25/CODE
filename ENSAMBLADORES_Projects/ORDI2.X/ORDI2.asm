__CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
    LIST P = 16F877A
    #include<p16f877a.inc>

    #define RS PORTD,2
    #define RW PORTD,3
    #define EN PORTD,4
    #define LCD_out PORTB

    CBLOCK 0x20

    ENDC

    ORG 0x00
    BCF STATUS, RP1
    BSF STATUS, RP0
    CLRF TRISD
    CLRF TRISB
    BCF STATUS, RP0
    CLRF PORTB
    CLRF PORTD
    CALL config_LCD
    CALL clean_screen

    loop

    CALL show_sentence ;Delizamiento  la derecha 
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_A
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_B
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_C
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_D
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_E
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_F
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_G
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_F ;Dezlizamiento a la izquierda
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_E
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_D
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_C
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_B
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_A
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL show_sentence
    MOVLW .1
    CALL delay_1_us
    CALL clean_screen
    MOVLW .1
    CALL delay_1_us
    
    CALL blink_sentence
    
    
    
    GOTO loop 


show_sentence
	MOVLW ' ' ;Textos que se mostraran en el LDC ASI en todos los SHOW_
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter

	RETURN

   show_A
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter

	RETURN
show_B
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter

	RETURN
	
show_C
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter

	RETURN
	
show_D
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter

	RETURN
	
show_E
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter
	

	RETURN
	
show_F
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter
	

	RETURN
	
	
show_G
	
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'U'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'A'
	CALL send_letter
	MOVLW ' '
	CALL send_letter
	MOVLW 'E'
	CALL send_letter
	MOVLW ' ' 
	CALL send_letter
	MOVLW 'M'
	CALL send_letter
	

	RETURN
    
    
blink_sentence
    MOVLW 3 ; Mostrar Letra por letra
    MOVWF 0x20 ; Guarda el valor en un registro
    BLINK_LOOP
        MOVLW 'T' ; Muestra la letra 'T' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW 'E' ; Muestra la letra 'E' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW ' ' ; Espacio en blanco para separar las letras
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW 'Q' ; Muestra la letra 'Q' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW 'U' ; Muestra la letra 'U' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW 'I' ; Muestra la letra 'I' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW 'E' ; Muestra la letra 'E' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW 'R' ; Muestra la letra 'R' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    MOVLW 'O' ; Muestra la letra 'O' para el parpadeo
	    CALL send_letter
	    CALL delay_s ; Retardo para el parpadeo
	    CALL clean_screen
	    MOVLW .2
            CALL delay_s

        DECFSZ 0x20, F ; Decrementa el contador de parpadeo
        GOTO BLINK_LOOP

    RETURN
    
send_letter
    BSF RS ; Modo de caracter
    BCF RW ; Modo de escritura
    MOVWF LCD_out ; Envía el dato al LCD
    BCF EN ; Fin del pulso de habilitación
    BSF EN ; Pulso de habilitación
    CALL delay_1_ms ; Retardo opcional para visualizar la letra
    RETURN

clean_screen
    BCF RS ; Modo de comando
    BCF RW ; Modo de escritura
    BSF EN ; Pulso de habilitación
    MOVLW b'00000001' ; Comando para limpiar la pantalla
    MOVWF LCD_out
    BCF EN ; Fin del pulso de habilitación
    MOVLW .10
    CALL delay_ms ; Retardo para esperar que se limpie la pantalla
    BSF EN ; Pulso de habilitación
    RETURN

config_LCD
    ; Inicialización aproximada (35-50 ms)
    BCF RS ; Modo de comando
    BCF RW ; Modo de escritura
    BSF EN ; Pulso de habilitación
    MOVLW .50
    CALL delay_ms
    ; Fin de la inicialización

    ; Comando function set
    MOVLW b'00001100'
    MOVWF LCD_out
    BCF EN ; Fin del pulso de habilitación
    CALL delay_1_ms
    BSF EN ; Pulso de habilitación

    ; Comando display
    MOVLW b'00111000'
    MOVWF LCD_out
    BCF EN ; Fin del pulso de habilitación
    CALL delay_1_ms
    BSF EN ; Pulso de habilitación
    RETURN

#include<delays_4MHz.inc>
END