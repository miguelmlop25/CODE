import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;

public class LENGUAJESFORM extends JDialog{
    static LinkedList<String> listaLenguajesProgramacion = new LinkedList<>();
    private JButton btnadd;
    private JButton btnaddfinal;
    private JButton btnaddprin;
    private JButton btnsalir;
    private JButton btnmostrar;
    private JPanel linkedlistlanguajes;


    public LENGUAJESFORM(JFrame parent){
        super(parent);
        setTitle("Lenguajes de programacion 2023");
        setContentPane(linkedlistlanguajes);
        setMinimumSize(new Dimension(650, 574));
        setModal(true);
        setLocationRelativeTo(parent);


        // Añadir elemento
        btnadd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listaLenguajesProgramacion.add(JOptionPane.showInputDialog("Ingresa un lenguaje"));
                System.out.println(listaLenguajesProgramacion);
            }
        });
        // Añadir elemento al final
        btnaddfinal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listaLenguajesProgramacion.addLast(JOptionPane.showInputDialog("Ingresa un lenguaje"));
                System.out.println(listaLenguajesProgramacion);
            }
        });
        // Añadir elmento al principio
        btnaddprin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listaLenguajesProgramacion.addFirst(JOptionPane.showInputDialog("Ingresa un lenguaje"));
                System.out.println(listaLenguajesProgramacion);
            }
        });
        // Mostrar lista de lenguajes
        btnmostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(listaLenguajesProgramacion);
                JOptionPane.showMessageDialog(null, listaLenguajesProgramacion);
                }
        });
        // Salir del programa
        btnsalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Saliendo");
                System.exit(0);
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        System.out.println("Programa elaborado por Miguel Monroy López");
        listaLenguajesProgramacion.add("C++");
        listaLenguajesProgramacion.add("Python");
        listaLenguajesProgramacion.add("Java");
        listaLenguajesProgramacion.add("C#");
        LENGUAJESFORM formulario = new LENGUAJESFORM(null);
    }
}
