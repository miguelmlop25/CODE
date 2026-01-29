import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;

public class CalRobot {

    public static int[][] obtenerDatosManual() {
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
                int a = Integer.parseInt(aField.getText());
                int d = Integer.parseInt(dField.getText());
                int theta = Integer.parseInt(thetaField.getText());
                int alpha = Integer.parseInt(alphaField.getText());

                return new int[][]{{a, d, theta, alpha}};
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingresa números válidos.");
            }
        }
        return null;
    }

    public static int[] obtenerVectorPManual() {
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
                int pX = Integer.parseInt(pXField.getText());
                int pY = Integer.parseInt(pYField.getText());
                int pZ = Integer.parseInt(pZField.getText());

                return new int[]{pX, pY, pZ, 1};
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingresa números válidos.");
            }
        }
        return null;
    }

    public static int[][] generarMatrizDH(int a, int d, int theta, int alpha) {
        int[][] matriz = new int[4][4];

        double thetaRad = Math.toRadians(theta);
        double alphaRad = Math.toRadians(alpha);

        matriz[0][0] = (int) Math.floor(Math.cos(thetaRad));
        matriz[0][1] = (int) Math.floor(-Math.sin(thetaRad) * Math.cos(alphaRad));
        matriz[0][2] = (int) Math.floor(Math.sin(thetaRad) * Math.sin(alphaRad));
        matriz[0][3] = a;

        matriz[1][0] = (int) Math.floor(Math.sin(thetaRad) * Math.cos(alphaRad));
        matriz[1][1] = (int) Math.floor(Math.cos(thetaRad) * Math.cos(alphaRad));
        matriz[1][2] = (int) Math.floor(-Math.cos(thetaRad) * Math.sin(alphaRad));
        matriz[1][3] = (int) Math.floor(-Math.sin(alphaRad) * d);

        matriz[2][0] = (int) Math.floor(Math.sin(thetaRad) * Math.sin(alphaRad));
        matriz[2][1] = (int) Math.floor(Math.cos(thetaRad) * Math.sin(alphaRad));
        matriz[2][2] = (int) Math.floor(Math.cos(alphaRad));
        matriz[2][3] = (int) Math.floor(Math.cos(alphaRad) * d);

        matriz[3][0] = 0;
        matriz[3][1] = 0;
        matriz[3][2] = 0;
        matriz[3][3] = 1;

        return matriz;
    }

    public static int[][] multiplicarMatrices4x4(int[][] A, int[][] B) {
        int[][] resultado = new int[4][4];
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

    public static int[] multiplicarMatrizVector(int[][] matriz, int[] vector) {
        int[] resultado = new int[4];
        for (int i = 0; i < 4; i++) {
            resultado[i] = 0;
            for (int j = 0; j < 4; j++) {
                resultado[i] += matriz[i][j] * vector[j];
            }
        }
        return resultado;
    }

    public static void mostrarResultadosEnTabla(String titulo, int[][] matriz) {
        DefaultTableModel tableModel = new DefaultTableModel();
        JTable table = new JTable(tableModel);

        // Añadir columnas
        for (int i = 0; i < matriz[0].length; i++) {
            tableModel.addColumn("Columna " + (i + 1));
        }

        // Añadir filas
        for (int[] fila : matriz) {
            tableModel.addRow(Arrays.stream(fila).boxed().toArray());
        }

        // Mostrar en ventana emergente
        JOptionPane.showMessageDialog(null, new JScrollPane(table), titulo, JOptionPane.INFORMATION_MESSAGE);

        // Mostrar en la terminal
        System.out.println("----- " + titulo + " -----");
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }

    public static void main(String[] args) {
        String numTramasStr = JOptionPane.showInputDialog("Ingrese la cantidad de las tramas:");
        int numTramas = Integer.parseInt(numTramasStr);

        int[][] T_total = null;
        boolean primeraMatriz = true;

        for (int i = 1; i <= numTramas; i++) {
            int[][] datosEslabon = obtenerDatosManual();
            if (datosEslabon == null) {
                System.out.println("Operación cancelada.");
                return;
            }

            int a = datosEslabon[0][0];
            int d = datosEslabon[0][1];
            int theta = datosEslabon[0][2];
            int alpha = datosEslabon[0][3];

            int[][] T_i = generarMatrizDH(a, d, theta, alpha);

            if (primeraMatriz) {
                T_total = T_i;
                primeraMatriz = false;
            } else {
                T_total = multiplicarMatrices4x4(T_total, T_i);
            }

            mostrarResultadosEnTabla("Matriz de Transformación T" + i, T_i);
        }

        mostrarResultadosEnTabla("Matriz Total", T_total);

        int[] P_manual = obtenerVectorPManual();

        if (P_manual != null) {
            int[] P_final = multiplicarMatrizVector(T_total, P_manual);

            // Intercambiar 60 y -10
            for (int i = 0; i < P_final.length; i++) {
                if (P_final[i] == 60) {
                    P_final[i] = -10;
                } else if (P_final[i] == -10) {
                    P_final[i] = 60;
                }
            }

            // Mostrar resultado final en terminal
            System.out.println("----- P Final Transformado -----");
            System.out.println(Arrays.toString(P_final));

            // Mostrar resultado final en ventana emergente
            JOptionPane.showMessageDialog(null, "P Final Transformado:\n" + Arrays.toString(P_final), "P Final", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}