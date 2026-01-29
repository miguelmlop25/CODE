package FORMULARIO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class Amigos extends JFrame {

    DefaultListModel modelo = new DefaultListModel();
    ArrayList<String> listaAmigos = new ArrayList<>();

    public Amigos() {
        initComponents();
        listaAmigos.add("Alberto");
        listaAmigos.add("Alberto");
        listaAmigos.add("Alberto");
        listaAmigos.add("Alberto");
        listaAmigos.add("Alberto");
        llenarJListAmigos();
    }

    public void llenarJListAmigos() {
        modelo.removeAllElements();
        for (int i = 0; i < listaAmigos.size(); i++) {
            modelo.addElement(listaAmigos.get(i));
        }
    }

    private void initComponents() {
        lblTitulo = new JLabel();

        getContentPane().setBackground(Color.black);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        //
        setLayout(new GridLayout(2, 1, 20, 20));
        //
        lblTitulo.setFont(new Font("Dialog", 0, 48));
        lblTitulo.setText("LENGUAJES DE PROGRAMACION");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(300, 60));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTitulo);

        JListAmigos = new JList<>();
        JListAmigos.setPreferredSize(new Dimension(60, 30));
        JListAmigos.setVisibleRowCount(5);
        JListAmigos.setModel(modelo);

        panelParteInferior = new JPanel();
        panelParteInferior.setBackground(Color.black);
        panelParteInferior.setLayout(new GridLayout(1, 2, 20, 20));
        add(panelParteInferior);
        panelParteInferior.add(add(new JScrollPane(JListAmigos)));

        //
        panelBotones = new JPanel();
        panelBotones.setBackground(Color.black);
        panelBotones.setLayout(new GridLayout(4, 1, 10, 10));
        panelParteInferior.add(panelBotones);

        //
        btnAgregar = new JButton("Agregar");
        btnBuscar = new JButton("Buscar");
        btnBorrar = new JButton("Borrar");
        btnSalir = new JButton("Salir");

        //
        btnAgregar.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        btnBuscarActionPerformed(event);
                    }
                }
        );
        btnBuscar.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        btnBuscarActionPerformed(event);
                    }
                }
        );
        btnBorrar.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        btnBorrarActionPerformed(event);
                    }
                }
        );
        btnSalir.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        btnSalirActionPerformed(event);
                    }
                }
        );

        panelBotones.add(btnAgregar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnBorrar);
        panelBotones.add(btnSalir);


    }

    public void btnAgregarActionPerformed(ActionEvent event) {
        String nombreAmigo = JOptionPane.showInputDialog("Escribe un nombre: ");
        if (nombreAmigo.equals("") || nombreAmigo == null) {
            return;
        }
        listaAmigos.add(nombreAmigo);
        llenarJListAmigos();
    }

    public void btnBuscarActionPerformed(ActionEvent event) {
        String nombreAmigo = JOptionPane.showInputDialog("Escribe un nombre a buscar: ");
        if (nombreAmigo.equals("") || nombreAmigo == null) {
            return;
        }
        if (listaAmigos.contains(nombreAmigo)) {
            JOptionPane.showInputDialog(this, "El amigo si se encuentra");
        } else {
            JOptionPane.showInputDialog(this, "El amigo no se encuentra");
        }
    }

    public void btnBorrarActionPerformed(ActionEvent event) {
        String nombreAmigo = JOptionPane.showInputDialog("Escribe un nombre a borrar: ");
        if (nombreAmigo.equals("") || nombreAmigo == null) {
            return;
        }
        Iterator<String> iterator = listaAmigos.iterator();
        while (iterator.hasNext()) {
            if (nombreAmigo.equals(iterator.next())) {
                iterator.remove();
                JOptionPane.showInputDialog(this, "El amigo se ha eliminado");
            }
        }
        llenarJListAmigos();
    }

    public void btnSalirActionPerformed(ActionEvent event) {
        System.exit(0);
    }

    public static void main(String[] args) {
        new Amigos().setVisible(true);
    }

    private JList<String> JListAmigos;
    private JLabel lblTitulo;
    private JButton btnAgregar;
    private JButton btnBuscar;
    private JButton btnBorrar;
    private JButton btnSalir;
    JPanel panelBotones;
    JPanel panelParteInferior;
}