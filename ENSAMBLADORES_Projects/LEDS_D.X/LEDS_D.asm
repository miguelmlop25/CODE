list    p=16F877A
#include <p16f877a.inc>

; Configuración de bits de fusión (fuse bits)
    __CONFIG _CP_OFF & _WDT_OFF & _PWRTE_ON & _HS_OSC

; Variables
    cblock  0x20         ; Definición de un banco de registros para variables
    endc

; Código principal
    org     0x00         ; Inicio de la memoria de programa
    goto    Inicio       ; Ir al inicio del programa

; Rutina de inicio
Inicio:
    banksel TRISC        ; Seleccionamos el banco del registro TRISC
    movlw   0x00         ; Ponemos todos los bits en 0 (0 = salida)
    movwf   TRISC        ; Configuramos el puerto C como salida

    banksel PORTC        ; Seleccionamos el banco del registro PORTC
    movlw   0xFF         ; Ponemos todos los bits en 1 (para encender los LEDs)
    movwf   PORTC        ; Asignamos el valor a PORTC, encendiendo todos los LEDs

Fin:
    goto    Fin          ; Bucle infinito para mantener los LEDs encendidos

    end