package HILOS_EJERCICIOFORMULARIO;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import static HILOS_EJERCICIOFORMULARIO.CargarArchivoEnArrayList.cargarArchivo;

public class FrmEjercicioHilo extends JFrame implements Runnable {
    private JTextArea txtEscrito;

    public FrmEjercicioHilo(){
        initComponents();
        leerArchivodeTexto();
    }

    private void initComponents(){
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);
        Container contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        txtEscrito = new JTextArea(20, 20);
        txtEscrito.setLineWrap(true);
        contenedor.add(txtEscrito, BorderLayout.CENTER);

        Thread guardarTexto = new Thread(this::run);
        guardarTexto.start();

        Thread revisarOrtografia = new Thread(this::run2);
        revisarOrtografia.start();
    }

    private void leerArchivodeTexto(){
        // Recuperar la información del archivo de texto
        try {
            FileReader fr = new FileReader("textoEscritoHilos.txt");
            BufferedReader br = new BufferedReader(fr);
            String nombre = br.readLine();
            txtEscrito.setText(nombre);
            br.close();
        } catch (IOException e) {
        }
    }

    // HILO PARA GUARDAR EL TEXTO ESCRITO
    public void run() {
        while (true) {
            // El hilo se duerme
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // El hilo despierta
            try {
                // Recuperar archivo de texto y guardar texto escrito
                FileWriter fw = new FileWriter("textoEscritoHilos.txt");
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write(txtEscrito.getText());
                bw.newLine();
                bw.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    // HILO PARA REVISAR ORTOGRAFIA
    public void run2() {
        ArrayList<String> diccionario = cargarArchivo("dict.txt");
        while (true) {
            // El hilo se duerme
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // El hilo despierta
            // Dividir el texto ingresado por el usuario palabra por palabra
            String textoIngresado = txtEscrito.getText();
            String[] palabras = textoIngresado.split("\\s+");
            boolean palabraincorrecta = false;
            // Comparar cada palabra ingresada con cada palabra en el diccionario
            for (String palabra : palabras) {
                if (!diccionario.contains(palabra)) {
                    // La palabra no está en el diccionario entonces se cambia a color rojo
                    txtEscrito.setBackground(Color.RED);
                    palabraincorrecta = true;
                    break;
                }
            }
            if (!palabraincorrecta) {
                // Las palabras si estan en el diccionario entonces se pone en verde
                txtEscrito.setBackground(Color.GREEN);
            }
        }
    }

    public static void main(String[] args) {
        FrmEjercicioHilo formhilos = new FrmEjercicioHilo();
        formhilos.setVisible(true);
    }
}
