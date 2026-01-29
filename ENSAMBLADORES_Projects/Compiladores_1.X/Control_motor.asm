#include <xc.h>

// Configuración del PIC
#pragma config FOSC = HS        // Oscilador externo de alta velocidad
#pragma config WDTE = OFF       // Watchdog Timer desactivado
#pragma config PWRTE = ON       // Power-up Timer habilitado
#pragma config BOREN = ON       // Brown-out Reset habilitado
#pragma config LVP = OFF        // Programación de baja tensión desactivada
#pragma config CPD = OFF        // Protección del código de datos desactivada
#pragma config WRT = OFF        // Protección de escritura desactivada
#pragma config CP = OFF         // Protección del código desactivada

#define _XTAL_FREQ 20000000     // Frecuencia del oscilador
#define SERVO_PIN PORTBbits.RB0 // Pin de control del servomotor

void init_servo(void);
void set_servo_angle(unsigned char angle);
void delay_ms(unsigned int milliseconds);

void main(void) {
    TRISB0 = 0; // Configura el pin RB0 como salida
    init_servo(); // Inicializa la configuración del servomotor

    while (1) {
        set_servo_angle(0); // Mueve el servomotor a 0 grados
        __delay_ms(1000); // Espera 1 segundo

        set_servo_angle(90); // Mueve el servomotor a 90 grados
        __delay_ms(1000); // Espera 1 segundo

        set_servo_angle(180); // Mueve el servomotor a 180 grados
        __delay_ms(1000); // Espera 1 segundo
    }
}

void init_servo(void) {
    // Configuración inicial para el servomotor, si es necesaria
    // En este caso, no se requiere configuración adicional
}

void set_servo_angle(unsigned char angle) {
    // Calcula el ancho del pulso en microsegundos para el ángulo deseado
    unsigned int pulse_width_us = 1000 + (angle * 1000 / 180);

    // Genera el pulso de control del servomotor
    SERVO_PIN = 1; // Establece el pin en alto
    __delay_us(pulse_width_us); // Mantiene el pin en alto por el ancho del pulso calculado
    SERVO_PIN = 0; // Establece el pin en bajo

    // Completa el período de 20 ms
    __delay_us(20000 - pulse_width_us);
}

void delay_ms(unsigned int milliseconds) {
    // Función de retardo en milisegundos
    while (milliseconds-- > 0) {
        __delay_ms(1);
    }
}
