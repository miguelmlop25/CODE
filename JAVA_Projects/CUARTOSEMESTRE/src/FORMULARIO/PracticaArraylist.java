package FORMULARIO;
/**
 *
 * @author migue
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;

public class PracticaArraylist extends JFrame {
    //Se declaran las variables que ocupara el formulario
    DefaultListModel modelo = new DefaultListModel();
    ArrayList<String> listaCelulares = new ArrayList<>();

    //Se declara el constructor del formulario
    public PracticaArraylist(){
        initComponents();
        listaCelulares.add("Xiaomi");
        listaCelulares.add("Huawei");
        listaCelulares.add("Samsung");
        listaCelulares.add("iPhone");
        listaCelulares.add("Motorola");
        listaCelulares.add("LG");
        listaCelulares.add("Oppo");
        listaCelulares.add("Realme");
        listaCelulares.add("One Plus");
        listaCelulares.add("Vivo");
        listaCelulares.add("Alcatel");
        listaCelulares.add("Lanix");
        llenarJListCelulares();
    }
    //Se declaran los metodos que ocupara el formulario por parte del usuario
    public void llenarJListCelulares(){
        modelo.removeAllElements();
        for(int i=0; i< listaCelulares.size(); i++){
            modelo.addElement(listaCelulares.get(i));
        }
    }

    //Se declara un metodo para inicializar los componentes del formulario
    private void initComponents(){
        lblTitulo = new JLabel();
        //Caracteristicas de la ventana
        getContentPane().setBackground(Color.orange);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        //Establecer un layout de 2 renglones y una columna
        setLayout(new GridLayout(2, 1, 20, 20));
        //Caracteristicas del titulo
        lblTitulo.setFont(new Font("Dialog", 0, 48));
        lblTitulo.setText("Celulares");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(300,60));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTitulo);

        JListCelulares = new JList<>();
        JListCelulares.setPreferredSize(new Dimension(60,30));
        JListCelulares.setVisibleRowCount(5);
        JListCelulares.setModel(modelo);

        panelParteInferior = new JPanel();
        panelParteInferior.setBackground(Color.orange);
        panelParteInferior.setLayout(new GridLayout(1,2,20,20));
        add(panelParteInferior);
        panelParteInferior.add(add(new JScrollPane(JListCelulares)));

        //Panel donde se colocaran los botones
        panelBotones = new JPanel();
        panelBotones.setBackground(Color.orange);
        panelBotones.setLayout(new GridLayout(4,1,10,10));
        panelParteInferior.add(panelBotones);

        //Se establecen los botones y se agregan al panel
        btnAgregar = new JButton("Agregar");
        btnBuscar = new JButton("Buscar");
        btnBorrar = new JButton("Borrar");
        btnSalir = new JButton("Salir");

        //eventos
        btnAgregar.addActionListener(
                new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent event){
                        btnAgregarActionPerformed(event);
                    }
                }
        );// fin btnAgregar.addActionListener
        btnBuscar.addActionListener(
                new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent event){
                        btnBuscarActionPerformed(event);
                    }
                }
        );// fin btnBuscar.addActionlistener
        btnBorrar.addActionListener(
                new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent event){
                        btnBorrarActionPerformed(event);
                    }
                }
        );//fin btnBorrar.addActionlistener
        btnSalir.addActionListener(
                new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent event){
                        btnSalirActionPerformed(event);
                    }
                }
        );
        // fin btnSalir.addActionListener
        panelBotones.add(btnAgregar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnBorrar);
        panelBotones.add(btnSalir);


    }
    //Listado de eventos
    public void btnAgregarActionPerformed(ActionEvent event){
        String nombreCelular = JOptionPane.showInputDialog("Escribe una marca: ");
        if (nombreCelular.equals("") || nombreCelular == null){
            return;
        }
        listaCelulares.add(nombreCelular);
        llenarJListCelulares();
    }

    public void btnBuscarActionPerformed (ActionEvent event){
        String nombreCelular = JOptionPane.showInputDialog("Escribe un celular a buscar: ");
        if(nombreCelular.equals("") || nombreCelular == null){
            return;
        }
        if(listaCelulares.contains(nombreCelular)){
            JOptionPane.showInputDialog(this, "El celulat si se encuentra");
        }else{
            JOptionPane.showInputDialog(this, "El celular no se encuentra");
        }
    }
    public void btnBorrarActionPerformed(ActionEvent event){
        String nombreCelular = JOptionPane.showInputDialog("Escribe un celular a borrar: ");
        if(nombreCelular.equals("") || nombreCelular == null){
            return;
        }
        Iterator<String>iterator = listaCelulares.iterator();
        while (iterator.hasNext()){
            if(nombreCelular.equals(iterator.next())){
                iterator.remove();
                JOptionPane.showInputDialog(this, "El celulat se ha eliminado");
            }
        }
        llenarJListCelulares();
    }
    public void btnSalirActionPerformed(ActionEvent event){
        System.exit(0);
    }
    // Se declara el metodo main para ejecutar el formulario
    public static void main(String[] args) {
        new PracticaArraylist().setVisible(true);
    }
    // Se declaran las controles que llevara el formulario
    private JList<String>JListCelulares;
    private JLabel lblTitulo;
    private JButton btnAgregar;
    private JButton btnBuscar;
    private JButton btnBorrar;
    private JButton btnSalir;
    JPanel panelBotones;
    JPanel panelParteInferior;
}
