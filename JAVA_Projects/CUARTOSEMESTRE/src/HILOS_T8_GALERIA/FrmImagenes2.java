package HILOS_T8_GALERIA;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FrmImagenes2 extends JFrame implements Runnable {
    // Se declaran las variables que ocupará el formulario
    Thread hilo1;

    // Se declara el construcctor del formulario
    public FrmImagenes2(){
        initComponents();
        hilo1 = new Thread(this);
        hilo1.start();
    }

    // Se declaran los métodos que ocupará el formulario por parte del usuario
    public void run(){
        int contadorAdelante = 1;
        int contadorAtras = 6;
        ImageIcon picture1, picture2, picture3;
        Random random = new Random();

        while (true){
            // El hilo duerme durante 2 segundos
            try{
                Thread.sleep(2000);

            } catch (InterruptedException e){
                e.printStackTrace();
            }

            // Hacer el cambio de imagen
            try{
                String nombreImagen1 = "p" + contadorAdelante + ".jpg";
                String nombreImagen2 = "p" + contadorAtras + ".jpg";
                String nombreImagen3 = "j" + (random.nextInt(10) + 1) + ".jpg";
                picture1 = new ImageIcon(getClass().getResource(nombreImagen1));
                picture2 = new ImageIcon(getClass().getResource(nombreImagen2));
                picture3 = new ImageIcon(getClass().getResource(nombreImagen3));
                imagen1.setIcon(picture1);
                imagen2.setIcon(picture2);
                imagen3.setIcon(picture3);
            } catch (Exception e){
                e.printStackTrace();
            }

            // Incrementar y decrementar los contadores
            contadorAdelante++;
            if(contadorAdelante > 6){
                contadorAdelante = 1;
            }
            contadorAtras--;
            if(contadorAtras < 1){
                contadorAtras = 6;
            }
        }
    }

    // Se declara un método para inicializar los componentes del formulario
    private void initComponents(){
        imagen1 = new JLabel();
        imagen2 = new JLabel();
        imagen3 = new JLabel();
        lblTitulo = new JLabel();

        // Características de la ventana
        getContentPane().setBackground(Color.black);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        // Establecer un layout de 2 renglones y una columna
        setLayout(new GridLayout(2, 2, 10, 10));

        // Características del título
        lblTitulo.setFont(new Font("Dialog", 0, 48));
        lblTitulo.setText("CINE");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(300, 60));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTitulo);

        // Panel donde se colocaron las imágenes
        panelImagenes = new JPanel();
        panelImagenes.setBackground(Color.black);
        panelImagenes.setLayout(new GridLayout(1, 3, 10, 10));
        add(panelImagenes);

        // Se establecen los tamaños de las etiquetas y se agregan al panel
        imagen1.setSize(200, 200);
        imagen2.setSize(200, 200);
        imagen3.setSize(200, 200);
        panelImagenes.add(imagen1);
        panelImagenes.add(imagen2);
        panelImagenes.add(imagen3);
    }

    // Se declara el método main para para ejecutar el formulario
    public static void main(String[] args) {
        new FrmImagenes2().setVisible(true);
    }

    // Se declaran los controles que llevará el formulario
    private JLabel lblTitulo;
    private JLabel imagen1;
    private JLabel imagen2;
    private JLabel imagen3;
    private JPanel panelImagenes;
}
