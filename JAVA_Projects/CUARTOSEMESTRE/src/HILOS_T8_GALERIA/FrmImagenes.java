package HILOS_T8_GALERIA;

import javax.swing.*;
import java.awt.*;

public class FrmImagenes extends JFrame implements Runnable {
    // Se declaran las variables que ocupará el formulario
    Thread hilo1;

    // Se declara el construcctor del formulario
    public FrmImagenes(){
        iniComponents();
        hilo1 = new Thread(this);
        hilo1.start();
    }

    // Se declaran los métodos que ocupará el formulario por parte del usuario
    public void run(){
        int contadorAdelante = 1;
        int contadorAtras = 6;
        ImageIcon picture1, picture2;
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
                picture1 = new ImageIcon(getClass().getResource(nombreImagen1));
                picture2 = new ImageIcon(getClass().getResource(nombreImagen2));
                imagen1.setIcon(picture1);
                imagen2.setIcon(picture2);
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
    private void iniComponents(){
        imagen1 = new JLabel();
        imagen2 = new JLabel();
        lblTitulo = new JLabel();

        // Carcateristicas de la ventana
        getContentPane().setBackground(Color.black);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        // Establecer un layout de 2 renglones y una columna
        setLayout(new GridLayout(2, 1, 10, 10));

        // Caracteristicas del titulo
        lblTitulo.setFont(new Font("Dialog", 0, 48));
        lblTitulo.setText("CINE");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(300, 60));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTitulo);

        // Panel donde se colocaron las imagenes
        panelImagenes = new JPanel();
        panelImagenes.setBackground(Color.black);
        panelImagenes.setLayout(new GridLayout(1, 2, 10, 10));
        add(panelImagenes);

        // Se establecen los tamaños de las etiquetas y se agregan al panel
        imagen1.setSize(300, 200);
        imagen2.setSize(300, 200);
        panelImagenes.add(imagen1);
        panelImagenes.add(imagen2);
    }

    // Se declara el método main para para ejecutar el formulario
    public static void main(String[] args) {
        new FrmImagenes().setVisible(true);
    }

    // Se declaran los controles que llevará el formulario
    private JLabel lblTitulo;
    private JLabel imagen1;
    private JLabel imagen2;
    JPanel panelImagenes;
}
