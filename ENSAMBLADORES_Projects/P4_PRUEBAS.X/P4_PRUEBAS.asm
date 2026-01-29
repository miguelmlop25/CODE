; Código de ejemplo para una calculadora simple en PIC16F877A
; Realiza operaciones de suma y resta

__CONFIG _FOSC_XT & _WDTE_OFF & _PWRTE_OFF & _BOREN_ON & _LVP_OFF & _CPD_OFF & _WRT_OFF & _CP_OFF
LIST P = 16F877A
#include <P16F877A.INC>

; Configuración del microcontrolador
;__CONFIG _CONFIG1, _CP_OFF & _XT_OSC

; Definición de registros
c equ 0x07 ; Registro de acarreo
porta equ 0x05 ; Puerto A
portb equ 0x06 ; Puerto B
trisa equ 0x85 ; Registro de configuración de dirección de Puerto A
trisb equ 0x86 ; Registro de configuración de dirección de Puerto B

; Inicialización
org 0x00
goto main

; Rutina principal
main:
    ; Configurar los pines de entrada y salida
    bsf STATUS, RP0 ; Seleccionar el banco de registros 1
    movlw b'00000000' ; Configurar RA0 y RA1 como entradas
    movwf trisa
    movlw b'00000000' ; Configurar RB0 como salida
    movwf trisb
    bcf STATUS, RP0 ; Volver al banco de registros 0

    ; Bucle principal
loop:
    ; Leer los valores de los pines de entrada
    btfsc porta, 0 ; ¿RA0 está en 0?
    goto subtraction ; Si es así, realiza una resta
    call addition ; Si no, realiza una suma
    goto loop

addition:
    ; Realizar la suma
    movf porta, W ; Leer el primer valor desde RA0
    addwf porta, 1, W ; Sumar el valor en RA1 y dejar el resultado en W
    btfsc STATUS, C ; ¿Hay acarreo?
    bsf portb, 0 ; Si es así, establecer el pin de salida en RB0
    bcf STATUS, C ; Borrar el bit de acarreo
    return

subtraction:
    ; Realizar la resta
    movf porta, W ; Leer el primer valor desde RA0
    subwf porta, 1, W ; Restar el valor en RA1 y dejar el resultado en W
    btfss STATUS, C ; ¿No hay acarreo?
    bsf portb, 0 ; Si es así, establecer el pin de salida en RB0
    bcf STATUS, C ; Borrar el bit de acarreo
    return

end
