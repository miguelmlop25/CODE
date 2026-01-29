package P04_Estructuras.AreasTarea.CondicionesSoluciones;

import javax.swing.*;

public class Comparar2Numeros {
    public static void main(String[] args) {
        int dato = 5;
        int numero;
        numero = Integer.parseInt(JOptionPane.showInputDialog("Escribe un numero: "));
        if (numero == dato) {
            JOptionPane.showMessageDialog(null, "El número es igual a 5");
        } else {
            JOptionPane.showMessageDialog(null, "El número es diferente a 5");
        }
    }
}
