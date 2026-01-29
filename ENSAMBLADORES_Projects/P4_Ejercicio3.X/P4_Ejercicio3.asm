; CONTADOR BINARIO DE 8 BITS 
__CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
LIST P = 16F877A
#include <P16F877A.INC>
; declaracion de registros de 1 byte
; almacenan valores temporales para hacer operaciones en el programa
CBLOCK 0x20     
registro_aux:1 
registro1:1
registro2:1                 
ENDC
; inicio del programa
    ORG 0x00             
    CLRF PORTB          ; limpia el puerto B
    BSF STATUS, RP0     ; acceso a banco 1
    CLRF TRISB          ; se establece el puerto B como salida
    BCF STATUS, RP0     ; acceso a banco 0
    CLRF registro_aux   
; incrementar contador     
loop_incrementar_contador
    INCF registro_aux,F      ; incrementa el valor para realizar el contador binario 
    CALL retardo             ; llama al retardo 
    MOVF registro_aux,W      ; coloca el valor de registro_aux en el acumulador W
    MOVWF PORTB              ; se muestra el valor a través de puerto B
    CALL retardo             ; llama al retardo 
    GOTO loop_incrementar_contador    ; si sobrepasa 0xff regresa a 0
    
retardo
    MOVLW 0xFF          
    MOVWF registro2
loop2
    MOVLW 0xFF      
    MOVWF registro1
loop
    DECFSZ registro1,F
    GOTO loop
    DECFSZ registro2,F
    GOTO loop2
    RETURN
END                    
      
       