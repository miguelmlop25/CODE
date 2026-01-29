package P05_TAREA.JuegoD;

import P04_Estructuras.EjercicioDados.Dado;

public class JuegoDados {
    public static void main(String[] args){
        System.out.println("JUEGO DE DADOS");
        int lanzamiento=1;
        int lanzamientoNum=10;
        int contador1=0;
        int contador2=0;

        // Computadora
        while(lanzamiento<=lanzamientoNum){
            lanzamiento++;
            System.out.println("--------------------");
            Dado dado1 = new Dado(6);
            dado1.lanzar();
            System.out.println("Computadora: "+ dado1.dobtenerValor());

        //USUARIO
            Dado dado2 = new Dado(6);
            dado2.lanzar();
            System.out.println("Usuario: "+ dado2.dobtenerValor());

            if (dado1.dobtenerValor() > dado2.dobtenerValor()){
                System.out.println("La computadora ganó");
                contador1++;
            }
            else if (dado1.dobtenerValor() < dado2.dobtenerValor()){
                System.out.println("El usuario ganó");
                contador2++;
            }
            if (dado1.dobtenerValor() == dado2.dobtenerValor()){
                System.out.println("Empate");
            }
        }
        System.out.println("--------------------");
        if (contador1 > contador2){
            System.out.println("El gran ganador es: La computadora ");
        }
        else{
            System.out.println("El gran ganador es: El usuario");
        }
    }
}
