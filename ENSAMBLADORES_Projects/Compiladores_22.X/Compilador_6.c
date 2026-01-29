#include <xc.h>
#include <pwm.h>

// Configuración del PIC
#pragma config FOSC = HS
#pragma config WDTE = OFF
#pragma config PWRTE = ON
#pragma config BOREN = ON
#pragma config LVP = OFF
#pragma config CPD = OFF
#pragma config WRT = OFF
#pragma config CP = OFF

#define _XTAL_FREQ 20000000

void main(void) {
    TRISA = 0; // Configura todo el puerto B como salida
    
    // Inicializa el módulo PWM
    OpenPWM1(0xFF); // Periodo máximo de 255
    
    while (1) {
        // Mover el servo a 0 grados
        SetDCPWM1(51); // Ciclo de trabajo de 0.5 ms (0 grados)
        __delay_ms(1000); // Espera 1 segundo
        
        // Mover el servo a 90 grados
        SetDCPWM1(102); // Ciclo de trabajo de 1 ms (90 grados)
        __delay_ms(1000); // Espera 1 segundo
        
        // Mover el servo a 180 grados
        SetDCPWM1(153); // Ciclo de trabajo de 1.5 ms (180 grados)
        __delay_ms(1000); // Espera 1 segundo
    }
}