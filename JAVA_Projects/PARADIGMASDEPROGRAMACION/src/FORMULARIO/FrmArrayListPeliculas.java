package FORMULARIO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;



public class FrmArrayListPeliculas extends JFrame {
    //Se declaran las variables que ocupara el formulario
    DefaultListModel modelo = new DefaultListModel();
    ArrayList<String> listaPeliculas = new ArrayList<>();

    //Se declara el constructor del formulario
    public FrmArrayListPeliculas() {
        initComponents();
        listaPeliculas.add("Avengers");
        listaPeliculas.add("Gato con botas");
        listaPeliculas.add("Jurassic Park");
        listaPeliculas.add("Venom");
        listaPeliculas.add("Batman");
        listaPeliculas.add("Batman2");
        listaPeliculas.add("Batman3");
        listaPeliculas.add("Batman4");
        listaPeliculas.add("Batman5");
        listaPeliculas.add("Batman6");

        llenarJListPeliculas();
    }

    //Se declaran los metodos que ocupara el formulario por parte del usuario
    public void llenarJListPeliculas() {
        modelo.removeAllElements();
        for (int i= 0; i < listaPeliculas.size(); i++) {
            modelo.addElement(listaPeliculas.get(i));
        }
    }

    //Se declara un metodo para inicializar los componentes del formulario
    private void initComponents() {
        lblTitulo = new JLabel();
        //Caracteristicas de la ventana
        getContentPane().setBackground(Color.black);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        //Establecer un layout de 2 renglones y una columna
        setLayout(new GridLayout(2, 1, 20, 20));
        //Caracteristicas del titulo
        lblTitulo.setFont(new Font("Dialog", 0, 48));
        lblTitulo.setText("AMIGOS");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(300, 60));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTitulo);

        JList<Object> JListPeliculas = new JList<>();
        JListPeliculas.setPreferredSize(new Dimension(60, 30));
        JListPeliculas.setVisibleRowCount(5);  //muestra cinco filas a la vez
        JListPeliculas.setModel(modelo);

        panelParteinferior = new JPanel();
        panelParteinferior.setBackground(Color.black);
        panelParteinferior.setLayout(new GridLayout(1, 2, 20, 20));
        add(panelParteinferior);
        panelParteinferior.add(add(new JScrollPane(JListPeliculas)));

        //Panel donde se colocaran los botones
        panelBotones = new JPanel();
        panelBotones.setBackground(Color.black);
        panelBotones.setLayout(new GridLayout(4, 1, 10, 10));
        panelParteinferior.add(panelBotones);

        //Se establecen los botones y se agregan al panel
        btnAgregar = new JButton("Agregar");
        btnBuscar = new JButton("Buscar");
        btnBorrar = new JButton("Borrar");
        btnSalir = new JButton("Salir");

        //eventos
        btnAgregar.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        btnAgregarActionPerformed(event);
                    }
                }
        );// fin btnAgregar.addActionListener
        btnBuscar.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) {
                        btnBuscarActionPerformed(event);
                    }
                }
        ); // fin btnBuscar.addActionlistener
        btnBorrar.addActionListener(
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent event) { btnBorrarActionPerformed(event);
                    }
                }
        ); //fin btnBorrar.addActionlistener
        btnSalir.addActionListener( new ActionListener() {
                                        @Override
                                        public void actionPerformed(ActionEvent event) {
                                            btnSalirActionPerformed(event);
                                        }
                                    }
        ); // fin btnSalir.addActionListener
        panelBotones.add(btnAgregar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnBorrar);
        panelBotones.add(btnSalir);
    }

    //Listado de eventos
    public void btnAgregarActionPerformed(ActionEvent event) {
        String nombrePelicula = JOptionPane.showInputDialog("Escribe un nombre: ");
        if (nombrePelicula.equals(" ") || nombrePelicula == null) {
            return;
        }
        listaPeliculas.add(nombrePelicula);
        llenarJListPeliculas();
    }

    public void btnBuscarActionPerformed(ActionEvent event) {
        String nombrePelicula = JOptionPane.showInputDialog("Escribe una pelicula a buscar: ");
        if  (nombrePelicula.equals("") || nombrePelicula == null) {
            return;
        }

        if (listaPeliculas.contains(nombrePelicula)) {
            JOptionPane.showMessageDialog(this, "La pelicula si se encuentra");
        } else {
            JOptionPane.showMessageDialog(this, "LA pelicula no se encuentra");
        }
    }

    public void btnBorrarActionPerformed(ActionEvent event) {
        String nombrePelicula = JOptionPane.showInputDialog("Escribe una pelicula a borrar: ");
        if  (nombrePelicula.equals("") || nombrePelicula == null) {
            return;
        }
        Iterator<String> iterador = listaPeliculas.iterator(); while (iterador.hasNext()) {
            if (nombrePelicula.equals(iterador.next())) { iterador.remove();
                JOptionPane.showMessageDialog(this, "La pelicula se ha eliminado");
            }
        }
        llenarJListPeliculas();
    }

    public void btnSalirActionPerformed(ActionEvent event) {
        System.exit(0);
    }


    // Se declara el metodo main para ejecutar el formulario
    public static void main(String[] args) {
        new FrmArrayListPeliculas().setVisible(true);
    }

    // Se declaran las controles que llevara el formulario private Jlist<String> JListPeliculas;
    private JLabel lblTitulo;
    private JButton btnAgregar;
    private JButton btnBuscar;
    private JButton btnBorrar;
    private JButton btnSalir;
    JPanel panelBotones;
    JPanel panelParteinferior;
}
