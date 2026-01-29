package PROGRAMA;

import javax.swing.*;

public class Principal {
    public static void main(String[] args){
        Cuadrilatero c1;
        float lado1, lado2;

        lado1 = Float.parseFloat(JOptionPane.showInputDialog("Digite el lado1: "));
        lado2 = Float.parseFloat(JOptionPane.showInputDialog("Digite el lado2: "));

        if(lado1 == lado2){  //es un cuadrado
            c1 = new Cuadrilatero(lado1);
        }
        else{
            c1 = new Cuadrilatero(lado1, lado2);
        }

        System.out.println("el perimetro es: " + c1.getPerimetro());
        System.out.println("el área es: " + c1.getArea());
    }
}
