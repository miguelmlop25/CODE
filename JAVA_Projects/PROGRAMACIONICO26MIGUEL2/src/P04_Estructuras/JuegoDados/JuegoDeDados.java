package P04_Estructuras.JuegoDados;

import P04_Estructuras.EjercicioDados.Dado;

public class JuegoDeDados {
    public static void main(String[] args){
        int num1=1;
        int num2=10;
        int c1=0;
        int c2=0;
        while(num1<=num2){
            num1++;
            System.out.println("--------------");
            Dado dado1 = new Dado(6);
            dado1.lanzar();
            System.out.println(dado1.dobtenerValor());
            Dado dado2 = new Dado(6);
            dado2.lanzar();
            System.out.println(dado2.dobtenerValor());
            if (dado1.dobtenerValor() > dado2.dobtenerValor()){
                System.out.println("Computadora ganó");
                c1++;
            }
            else{
                System.out.println("Usuario ganó");
                c2++;
            }
            if (dado1.dobtenerValor() == dado2.dobtenerValor()){
                System.out.println("Empate");
            }
        }
        System.out.println("-------------");
        if (c1 > c2){
            System.out.println("Ganador: La computadora ");
        }
        else{
            System.out.println("Ganador: El usuario");
        }
    }
}

