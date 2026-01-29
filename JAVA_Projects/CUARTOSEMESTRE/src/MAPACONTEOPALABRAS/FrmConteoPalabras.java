package MAPACONTEOPALABRAS;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;

public class FrmConteoPalabras extends JFrame {
    DefaultTableModel model = new DefaultTableModel();
    Map<String, Integer> frecuencias = new HashMap<>();

    // Se declara el constructor del formulario
    public FrmConteoPalabras(){
        initComponents();
        crearMapa();
        llenarTabla();
    }

    private void crearMapa(){
        String enunciado = "melville-moby_dick.txt";
        // Cadena para almacenar el contenido sin signos de puntuación
        StringBuilder content = new StringBuilder();
        try (
                BufferedReader br = new BufferedReader(new FileReader(enunciado))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Separar la línea en palabras usando espacios como separador
                String[] words = line.split("\\s+");
                for (String word : words) {
                    // Eliminar signos de puntuación
                    String newWord = word.replaceAll("\\p{Punct}", "");
                    // Agregar la palabra sin signos de puntuación a la cadena
                    content.append(newWord).append(" ");
                }
                // Agregar salto de línea después de cada línea
                content.append("\n");
            }
        } catch (
                IOException e) {
            System.err.format("Error de E/S: %s%n", e);
        }
        // Imprimir el contenido sin signos de puntuación
        System.out.println(content.toString());

        // divide el enunciado en tokens
        String[] tokens = content.toString().split(" ");
        // procesamiento del texto de entrada
        for (String token : tokens) {
            String palabra = token.toLowerCase();
            if (frecuencias.containsKey(palabra)) {
                int cuenta = frecuencias.get(palabra);
                frecuencias.put(palabra, cuenta + 1);
            } else {
                frecuencias.put(palabra, 1);
            }
        }
    }

    private void llenarTabla(){
        // Se pasan los datos a la JTable
        Object[] fila = new Object[2];
        Set<String> claves = frecuencias.keySet(); // Obtiene las claves
        // Ordena las claves
        TreeSet<String> clavesOrdenadas = new TreeSet<>(claves);
        for (String clave : clavesOrdenadas){
            fila[0] = clave;
            fila[1] = frecuencias.get(clave);
            model.addRow(fila);
        }
    }

    private void initComponents(){
        JPanel panel = new JPanel(new BorderLayout());
        // Crea una tabla
        JTable table = new JTable(model);
        // barra para deslizar y mostrar todos el contenido de la tabla
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(400, 400));
        model.addColumn("Palabra");
        model.addColumn("No. de ocurrencias");
        panel.add(table.getTableHeader(), BorderLayout.NORTH);

        // Agrega el contenido de la tabla al centro del contenedor
        panel.add(scrollPane, BorderLayout.CENTER);
        setContentPane(panel);
        // Caracteristicas de la ventana
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(450, 400);

        setTitle("Frecuencia de palabras de un artículo de texto");
        setLocationRelativeTo(null);
    }

    // Se declara el método main para ejecutar el formulario
    public static void main(String[] args) {
        new FrmConteoPalabras().setVisible(true);
    }
}
