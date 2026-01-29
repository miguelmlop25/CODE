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
    TRISB0 = 0; // Configura el pin RB0 como salida

    while (1) {
        PORTBbits.RB0 = 1; // Enciende el LED
        __delay_ms(500); // Espera 500 ms
        PORTBbits.RB0 = 0; // Apaga el LED
        __delay_ms(500); // Espera 500 ms
	PORTBbits.RB0 = 1; // Apaga el LED
        __delay_ms(500); // Espera 500 ms
	PORTBbits.RB0 = 1; // Apaga el LED
        __delay_ms(500); // Espera 500 ms
	PORTBbits.RB0 = 0; // Apaga el LED
        __delay_ms(500); // Espera 500 ms
    }
}
