package VENTASVIDEOJUEGOS;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JTextArea;

public class FrmVideojuegos extends JFrame {
    DefaultTableModel model = new DefaultTableModel();
    JTextArea resultadoTextArea = new JTextArea();

    // Se declara el constructor del formulario
    public FrmVideojuegos(){
        initComponents();
        obtenerDatos();
        //llenarTabla(videojuegos);
    }

    private void obtenerDatos() {
        //Recuperar los datos de un archivo de texto
        ArchivoVideojuego archivox = new ArchivoVideojuego("ventas_videojuegos.txt");
        archivox.crearArchivo();
        List<Videojuego> videojuegos = archivox.leerDeArchivo();
    }

    private void llenarTabla(List<Videojuego> listaVideojuegos){
        // Primero se limpia la tabla
        for (int i=0; i<model.getRowCount(); i++){
            model.removeRow(i);
            i=i-1;
        }

        //  Se pasan los datos de videojuegos a la JTable
        Object[] fila = new Object[10];
        for (Videojuego aux  : listaVideojuegos){
            fila[0] = aux.getIndice();
            fila[1] = aux.getTitulo();
            fila[2] = aux.getPlataforma();
            fila[3] = aux.getAnio();
            fila[4] = aux.getGenero();
            fila[5] = aux.getPublisher();
            fila[6] = aux.getVentas_NA();
            fila[7] = aux.getVentas_EU();
            fila[8] = aux.getVentas_JP();
            fila[9] = aux.getVentas_Globales();
            model.addRow(fila);
        }
    }

    // Se declara un método para inicializar los componentes del formulario
    private void initComponents() {
        //Recuperar los datos de un archivo de texto
        ArchivoVideojuego archivox = new ArchivoVideojuego("ventas_videojuegos.txt");
        archivox.crearArchivo();
        List<Videojuego> videojuegos = archivox.leerDeArchivo();

        JPanel panel = new JPanel(new BorderLayout());
        JPanel panelTabla = new JPanel(new BorderLayout());
        JPanel panelBotones = new JPanel(new GridLayout(3, 3));


        ////
        // 1 Mostrar solo los títulos de los videojuegos
        JButton btnmostrarTitulo = new JButton("Mostrar solo los títulos de los videojuegos");
        btnmostrarTitulo.addActionListener(e -> {
            List<String> titulos = videojuegos.stream()
                    .map(Videojuego::getTitulo)
                    .collect(Collectors.toList());
            resultadoTextArea.setText("TITULOS DE LOS VIDEOJUEGOS:\n");
            titulos.forEach(titulo -> resultadoTextArea.append(titulo + "\n"));
        });
        panelBotones.add(btnmostrarTitulo);
        /////


        ////
        // 2 Mostrando la columna Año
        JButton btnmostrarAnio = new JButton("Mostrar los datos de la columna Año");
        btnmostrarAnio.addActionListener(e -> {
            List<Integer> anios = videojuegos.stream()
                    .map(Videojuego::getAnio)
                    .collect(Collectors.toList());
            resultadoTextArea.setText("AÑO DE LOS VIDEOJUEGOS:\n");
            anios.forEach(anio -> resultadoTextArea.append(anio + "\n"));
        });
        panelBotones.add(btnmostrarAnio);
        ////


        ////
        // 3 Suma de los valores de la columna Ventas_NA
        JButton btnsumaVentas_NA = new JButton("Sumar los valores de la columna Ventas_NA");
        btnsumaVentas_NA.addActionListener(e -> {
        double sumaVentas_NA = videojuegos.stream()
                .mapToDouble(Videojuego::getVentas_NA)
                .sum();
            resultadoTextArea.setText("LA SUMA DE LOS VALORES DE LA COLUMNA Ventas_NA ES:\n" + sumaVentas_NA);
        });
        panelBotones.add(btnsumaVentas_NA);
        ////


        ////
        // 4 Obtener los valores máximo y mínimo de Ventas_JP
        JButton btnmaxminVentas_JP = new JButton("Obtener los valores máximo y mínimo de Ventas_JP");
        btnmaxminVentas_JP.addActionListener(e -> {
            double maxValorVentas_JP = videojuegos.stream()
                    .mapToDouble(videojuego -> videojuego.getVentas_JP())
                    .max()
                    .orElse(0.0);
            double minValorVentas_JP = videojuegos.stream()
                    .mapToDouble(videojuego -> videojuego.getVentas_JP())
                    .min()
                    .orElse(0.0);
            resultadoTextArea.setText("EL VALOR MÁXIMO DE Ventas_JP ES: " + maxValorVentas_JP + "\n" + "EL VALOR MÍNIMO DE Ventas_JP ES: " + minValorVentas_JP);
        });
        panelBotones.add(btnmaxminVentas_JP);
        ////


        ////
        // 5 Promedio de las ventas globales
        JButton btnpromedioVentasGlobales = new JButton("Obtener el promedio de las ventas globales");
        btnpromedioVentasGlobales.addActionListener(e -> {
            double promedioVentasGlobales = videojuegos.stream()
                    .mapToDouble(videojuego -> videojuego.getVentas_Globales())
                    .average()
                    .orElseThrow(IllegalStateException::new);
            resultadoTextArea.setText("EL PROMEDIO DE LAS VENTAS GLOBALES ES: " + promedioVentasGlobales);
        });
        panelBotones.add(btnpromedioVentasGlobales);
        ////


        ////
        // 6 Mostrar solamente las columnas Titulo y Plataforma
        JButton btntituloYPlataforma = new JButton("Datos de las columnas Titulo y Plataforma");
        btntituloYPlataforma.addActionListener(e -> {
            List<Videojuego> tituloYPlataforma = videojuegos.stream()
                    .collect(Collectors.toList());
            resultadoTextArea.setText("TITULO                                                     | PLATAFORMA\n");
            tituloYPlataforma.forEach(videojuego -> resultadoTextArea.append(String.format("%-50s | %s\n", videojuego.getTitulo(), videojuego.getPlataforma())));
        });
        panelBotones.add(btntituloYPlataforma);
        ////


        ////
        // 7 Mostrar todos los datos
        JButton btnMostrarTodos = new JButton("Mostrar todos los Videojuegos");
        btnMostrarTodos.addActionListener(e -> {
            llenarTabla(videojuegos);
            setTitle("Videojuegos");
        });
        panelBotones.add(btnMostrarTodos);
        ////


        // 8 Salir
        JButton btnSalir = new JButton("Salir");
        btnSalir.addActionListener(e -> {
            System.exit(0);
        });
        panelBotones.add(btnSalir);
        //

        // Crea una tabla
        JTable table = new JTable(model);
        model.addColumn("Indice");
        model.addColumn("Título");
        model.addColumn("Plataforma");
        model.addColumn("Año");
        model.addColumn("Género");
        model.addColumn("Publisher");
        model.addColumn("Ventas_NA");
        model.addColumn("Ventas_EU");
        model.addColumn("Ventas_JP");
        model.addColumn("Ventas_Globales");


        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

        panelTabla.add(table, BorderLayout.CENTER);
        panelTabla.add(table.getTableHeader(), BorderLayout.NORTH);
        // Agrega el contenido de la tabla al centro del contenedor
        panel.add(panelBotones, BorderLayout.SOUTH);
        panel.add(panelTabla, BorderLayout.CENTER);

        // Agrega el text area para mostrar resultados
        panel.add(resultadoTextArea, BorderLayout.NORTH);

        pack();
        setContentPane(scrollPane);
        // Características de la ventana
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setTitle("Videojuegos");
        setLocationRelativeTo(null);
    }

    // Se declara el método main para ejecutar el formulario
    public static void main(String[] args) {
        new FrmVideojuegos().setVisible(true);
    }
}

