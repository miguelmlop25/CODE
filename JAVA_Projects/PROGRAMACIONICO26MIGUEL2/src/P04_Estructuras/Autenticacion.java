package P04_Estructuras;

import java.util.Scanner;

public class Autenticacion {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String user = "joseg";
        String pass = "laBeca123";
        boolean autenticado=false;
        int intentos=0;
        System.out.println("Programa de autenticación básico");
        do{
            System.out.print("USusario: ");
            String usuario = entrada.next();
            System.out.print("Contraseña: ");
            String password = entrada.next();
            // Verifica que los datos sean iguales
            if(usuario.equals(user) && password.equals(pass)){
                autenticado=true;
            }
            else {
                intentos++;
                System.out.println("Usuario y/o contraseña incorrectos");
                System.out.println("Intento "+ intentos + " de 3");
                System.out.println();
            }

        }while (intentos < 3 && !autenticado);
        if (intentos==3 && !autenticado) {
            System.out.println("**************Número de intentos excedidos");
            return;
        }
        System.out.println("*************Bienvenido, puedes continuar.");
    }
}
