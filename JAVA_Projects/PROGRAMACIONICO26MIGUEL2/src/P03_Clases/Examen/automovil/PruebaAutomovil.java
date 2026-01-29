package P03_Clases.Examen.automovil;

public class PruebaAutomovil {
    public static void main(String[] args){
        Automovil auto = new Automovil(2020, "Nissan", 0);
        auto.acelerar();
        System.out.println("La velocidad es "+ auto.obtenerVelocidad());
        auto.acelerar();
        System.out.println("La velocidad es "+ auto.obtenerVelocidad());
        auto.acelerar();
        System.out.println("La velocidad es "+ auto.obtenerVelocidad());
        auto.acelerar();
        System.out.println("La velocidad es "+ auto.obtenerVelocidad());
        auto.acelerar();
        System.out.println("La velocidad es "+ auto.obtenerVelocidad());
        auto.frenar();
        auto.frenar();
        auto.frenar();
        auto.frenar();
        auto.frenar();
        System.out.println("La velocidad es " + auto.obtenerVelocidad());
    }
}
