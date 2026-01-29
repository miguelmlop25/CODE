#include <xc.h>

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
    TRISA0 = 0; // Configura el pin A0 como salida
    
    while (1) {
        // Girar el servo a 30 grados
        PORTAbits.RA0 = 1;
        __delay_us(600); // Pulso de 0.6 ms
        PORTAbits.RA0 = 0;
        __delay_ms(2500); // Espera 2500 ms
        
        // Girar el servo a 60 grados
        PORTAbits.RA0 = 1;
        __delay_us(1200); // Pulso de 1.2 ms
        PORTAbits.RA0 = 0;
        __delay_ms(2500); // Espera 2500 ms
        
        // Girar el servo a 90 grados
        PORTAbits.RA0 = 1;
        __delay_us(1800); // Pulso de 1.8 ms
        PORTAbits.RA0 = 0;
        __delay_ms(2500); // Espera 2500 ms
    }
}