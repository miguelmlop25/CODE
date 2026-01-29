package P05_TAREA.Colores;

public class PruebaRuleta {
    public static void main(String[] args) {
        java.util.Scanner in = new java.util.Scanner(System.in);
        int opcionMenu = -1;
        Ruleta ruleta;

        while(opcionMenu != 2){
            System.out.println("\nMENU");
            System.out.println("1) Probar ruleta");
            System.out.println("2) Salir");
            System.out.print("Opcion del menu: ");
            opcionMenu = in.nextInt();

            char tipo;
            switch(opcionMenu){
                case 1:
                System.out.print("Ingresa número: ");
                int numero = in.nextInt();
                ruleta = new Ruleta(numero);
                System.out.println("Color = " + ruleta.obtenerColorCasilla());
                break;
                case 2:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no valida digite 1 o 2");
                    break;
            }
        }
    }
}



