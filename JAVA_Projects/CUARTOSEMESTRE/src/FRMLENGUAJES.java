import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.PrintStream;
import java.util.LinkedList;

public class FRMLENGUAJES extends JDialog {
    static LinkedList<String> listaLenguajesProgramacion = new LinkedList<>();
    private JButton btnmostrar;
    private JButton btnadd;
    private JButton btnaddfinal;
    private JButton btnaddprin;
    private JButton btnsalir;
    private JLabel JLABEL;
    private JLabel jlabelicon;
    private JPanel linkedlistlanguajes;
    private JLabel jlabelautor;
    private JTextArea miTextArea;

    public FRMLENGUAJES (JFrame parent) {
        super(parent);
        setTitle("Lenguajes de programacion 2023");
        setContentPane(linkedlistlanguajes);
        setMinimumSize(new Dimension(700, 630));
        setModal(true);
        setLocationRelativeTo(parent);

        //Programa elaborado por Miguel Monroy López
        listaLenguajesProgramacion.add("C++");
        listaLenguajesProgramacion.add("Python");
        listaLenguajesProgramacion.add("Java");
        listaLenguajesProgramacion.add("C#");

        PrintStream out = new PrintStream(new TextAreaOutputStream(miTextArea));
        System.setOut(out);

        // Añadir elemento
        btnadd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listaLenguajesProgramacion.add(JOptionPane.showInputDialog("Ingresa un lenguaje de programación"));
                System.out.println(listaLenguajesProgramacion);
            }
        });

        // Añadir elemento al final
        btnaddfinal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listaLenguajesProgramacion.addLast(JOptionPane.showInputDialog("Ingresa un lenguaje de programación"));
                System.out.println(listaLenguajesProgramacion);
            }
        });

        // Añadir elemento al principio
        btnaddprin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listaLenguajesProgramacion.addFirst(JOptionPane.showInputDialog("Ingresa un lenguaje de programación"));
                System.out.println(listaLenguajesProgramacion);
            }
        });

        // Mostrar lista de lenguajes
        btnmostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(listaLenguajesProgramacion);
            }
        });

        // salir del programa
        btnsalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Saliendo...");
                System.exit(0);
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        FRMLENGUAJES formulario = new FRMLENGUAJES(null);
    }
}
