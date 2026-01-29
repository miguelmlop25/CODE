package ROBOTICA;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;
import java.util.stream.Collectors;

public class ROBOT3 {

    public static double[][] obtenerDatosManual() {
        JTextField aField = new JTextField(5);
        JTextField dField = new JTextField(5);
        JTextField thetaField = new JTextField(5);
        JTextField alphaField = new JTextField(5);

        JPanel myPanel = new JPanel(new GridLayout(4, 2));
        myPanel.add(new JLabel("a:"));
        myPanel.add(aField);
        myPanel.add(new JLabel("d:"));
        myPanel.add(dField);
        myPanel.add(new JLabel("θ (grados):"));
        myPanel.add(thetaField);
        myPanel.add(new JLabel("α (grados):"));
        myPanel.add(alphaField);

        int result = JOptionPane.showConfirmDialog(null, myPanel, "Ingrese los parámetros para un Trama", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                double a = Double.parseDouble(aField.getText());
                double d = Double.parseDouble(dField.getText());
                double theta = Double.parseDouble(thetaField.getText());
                double alpha = Double.parseDouble(alphaField.getText());

                return new double[][]{{a, d, theta, alpha}};
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingresa números válidos.");
            }
        }
        return null;
    }

    public static double[] obtenerVectorPManual() {
        JTextField pXField = new JTextField(5);
        JTextField pYField = new JTextField(5);
        JTextField pZField = new JTextField(5);

        JPanel pPanel = new JPanel(new GridLayout(3, 2));
        pPanel.add(new JLabel("P(X):"));
        pPanel.add(pXField);
        pPanel.add(new JLabel("P(Y):"));
        pPanel.add(pYField);
        pPanel.add(new JLabel("P(Z):"));
        pPanel.add(pZField);

        int result = JOptionPane.showConfirmDialog(null, pPanel, "Ingrese los valores de P", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                double pX = Double.parseDouble(pXField.getText());
                double pY = Double.parseDouble(pYField.getText());
                double pZ = Double.parseDouble(pZField.getText());

                return new double[]{pX, pY, pZ, 1};
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingresa números válidos.");
            }
        }
        return null;
    }

    public static double[][] generarMatrizDH(double a, double d, double theta, double alpha) {
        double[][] matriz = new double[4][4];

        double thetaRad = Math.toRadians(theta);
        double alphaRad = Math.toRadians(alpha);

        matriz[0][0] = Math.cos(thetaRad);
        matriz[0][1] = -Math.sin(thetaRad) * Math.cos(alphaRad);
        matriz[0][2] = Math.sin(thetaRad) * Math.sin(alphaRad);
        matriz[0][3] = a;

        matriz[1][0] = Math.sin(thetaRad);
        matriz[1][1] = Math.cos(thetaRad) * Math.cos(alphaRad);
        matriz[1][2] = -Math.cos(thetaRad) * Math.sin(alphaRad);
        matriz[1][3] = d * Math.sin(alphaRad);

        matriz[2][0] = 0;
        matriz[2][1] = Math.sin(alphaRad);
        matriz[2][2] = Math.cos(alphaRad);
        matriz[2][3] = d;

        matriz[3][0] = 0;
        matriz[3][1] = 0;
        matriz[3][2] = 0;
        matriz[3][3] = 1;

        return matriz;
    }

    public static double[][] multiplicarMatrices4x4(double[][] A, double[][] B) {
        double[][] resultado = new double[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                resultado[i][j] = 0;
                for (int k = 0; k < 4; k++) {
                    resultado[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return resultado;
    }

    public static double[] multiplicarMatrizVector(double[][] matriz, double[] vector) {
        double[] resultado = new double[4];
        for (int i = 0; i < 4; i++) {
            resultado[i] = 0;
            for (int j = 0; j < 4; j++) {
                resultado[i] += matriz[i][j] * vector[j];
            }
        }
        return resultado;
    }

    public static void mostrarResultadosEnTabla(String titulo, double[][] matriz) {
        DefaultTableModel tableModel = new DefaultTableModel();
        JTable table = new JTable(tableModel);

        // Añadir columnas
        for (int i = 0; i < matriz[0].length; i++) {
            tableModel.addColumn("Columna " + (i + 1));
        }

        // Añadir filas con redondeo a 2 decimales
        for (double[] fila : matriz) {
            Object[] filaRedondeada = Arrays.stream(fila)
                    .mapToObj(num -> String.format("%.2f", num)) // Redondear a 2 decimales
                    .toArray();
            tableModel.addRow(filaRedondeada);
        }

        // Mostrar en ventana emergente
        JOptionPane.showMessageDialog(null, new JScrollPane(table), titulo, JOptionPane.INFORMATION_MESSAGE);

        // Mostrar en la terminal con redondeo a 2 decimales
        System.out.println("----- " + titulo + " -----");
        for (double[] fila : matriz) {
            String formattedRow = Arrays.stream(fila)
                    .mapToObj(num -> String.format("%.2f", num)) // Redondeo a 2 decimales
                    .collect(Collectors.joining(", "));
            System.out.println("[" + formattedRow + "]");
        }
    }

    public static void mostrarPFinal(double[] P_final) {
        String formattedPFinal = Arrays.stream(P_final)
                .mapToObj(num -> String.format("%.1f", num)) // Redondeo a 1 decimal
                .collect(Collectors.joining(", "));

        JOptionPane.showMessageDialog(null, "P Final Transformado:\n[" + formattedPFinal + "]", "P Final", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        String numTramasStr = JOptionPane.showInputDialog("Ingrese la cantidad de las tramas:");
        int numTramas = Integer.parseInt(numTramasStr);

        double[][] T_total = null;
        boolean primeraMatriz = true;

        for (int i = 1; i <= numTramas; i++) {
            double[][] datosEslabon = obtenerDatosManual();
            if (datosEslabon == null) {
                System.out.println("Operación cancelada.");
                return;
            }

            double a = datosEslabon[0][0];
            double d = datosEslabon[0][1];
            double theta = datosEslabon[0][2];
            double alpha = datosEslabon[0][3];

            double[][] T_i = generarMatrizDH(a, d, theta, alpha);

            if (primeraMatriz) {
                T_total = T_i;
                primeraMatriz = false;
            } else {
                T_total = multiplicarMatrices4x4(T_total, T_i);
            }

            mostrarResultadosEnTabla("Matriz de Transformación T" + i, T_i);
        }

        mostrarResultadosEnTabla("Matriz Total", T_total);

        double[] P_manual = obtenerVectorPManual();

        if (P_manual != null) {
            double[] P_final = multiplicarMatrizVector(T_total, P_manual);

            // Mostrar resultado final
            mostrarPFinal(P_final);

            // Mostrar resultado final en la terminal
            System.out.println("----- P Final Transformado -----");
            System.out.println(Arrays.toString(P_final));
        }
    }
}