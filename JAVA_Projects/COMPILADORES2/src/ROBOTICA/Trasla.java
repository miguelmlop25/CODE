package ROBOTICA;

import java.util.Scanner;

public class Trasla {
    // Método para convertir grados a radianes
    public static double gradosARadianes(double grados) {
        return grados * Math.PI / 180.0; // Convierte grados a radianes
    }

    // Método para redondear un número a decimales
    public static double redondear(double valor, int decimales) {
        double factor = Math.pow(10, decimales); // Calcula el factor de redondeo
        return Math.round(valor * factor) / factor; // Redondea el valor
    }

    // Método para imprimir una matriz 4x4
    public static void imprimirMatriz(double[][] matriz) {
        for (int i = 0; i < 4; i++) { // Itera sobre las filas
            for (int j = 0; j < 4; j++) { // Itera sobre las columnas
                System.out.print(redondear(matriz[i][j], 4) + "\t"); // Imprime cada elemento redondeado
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Crea un objeto Scanner para leer la entrada del usuario

        // Leer el número de tramas
        System.out.print("Ingrese el número de tramas: ");
        int n = scanner.nextInt(); // Lee el número de tramas

        // Matriz identidad para iniciar la multiplicación
        double[][] matrizGlobal = {
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}
        };

        // Leer las tramas y calcular manualmente
        for (int i = 0; i < n; i++) {
            System.out.println("\nTrama " + (i + 1) + ": ");
            System.out.print("a: ");
            double a = scanner.nextDouble(); // Lee el parámetro 'a'
            System.out.print("d: ");
            double d = scanner.nextDouble(); // Lee el parámetro 'd'
            System.out.print("θ (en grados): ");
            double theta = scanner.nextDouble(); // Lee el ángulo θ en grados
            System.out.print("α (en grados): ");
            double alpha = scanner.nextDouble(); // Lee el ángulo α en grados

            // Convertir los ángulos a radianes
            double thetaRad = gradosARadianes(theta);
            double alphaRad = gradosARadianes(alpha);

            // Construir la matriz traslacion manualmente usando la nueva fórmula
            double[][] matrizDH = new double[4][4];

            // Primera trama
            matrizDH[0][0] = Math.cos(thetaRad);
            matrizDH[0][1] = -Math.sin(thetaRad);
            matrizDH[0][2] = 0;
            matrizDH[0][3] = a;

            // Segunda trama
            matrizDH[1][0] = Math.sin(thetaRad) * Math.cos(alphaRad);
            matrizDH[1][1] = Math.cos(thetaRad) * Math.cos(alphaRad);
            matrizDH[1][2] = -Math.sin(alphaRad);
            matrizDH[1][3] = -Math.sin(thetaRad) * d;

            // Tercera trama
            matrizDH[2][0] = Math.sin(thetaRad) * Math.sin(alphaRad);
            matrizDH[2][1] = Math.cos(thetaRad) * Math.sin(alphaRad);
            matrizDH[2][2] = Math.cos(alphaRad);
            matrizDH[2][3] = Math.cos(alphaRad) * d;

            // Cuarta trama
            matrizDH[3][0] = 0;
            matrizDH[3][1] = 0;
            matrizDH[3][2] = 0;
            matrizDH[3][3] = 1;

            // Imprimir la matriz de la trama actual
            System.out.println("Matriz tralacion para la trama " + (i + 1) + ":");
            imprimirMatriz(matrizDH);

            // Multiplicar la matriz global por la matriz manualmente (sin atajos)
            double[][] resultado = new double[4][4];

            // Realizar las multiplicaciones entre las matrices (4x4)
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    resultado[row][col] = 0; // Inicializa el elemento en cero
                    for (int k = 0; k < 4; k++) {
                        resultado[row][col] += matrizGlobal[row][k] * matrizDH[k][col]; // Suma los productos para obtener el nuevo elemento
                    }
                }
            }

            // Actualizar la matriz global con el resultado de la multiplicación
            matrizGlobal = resultado; // La nueva matriz global es el resultado de la multiplicación
        }

        // Leer el punto en el último sistema de referencia
        System.out.println("\nIngrese las coordenadas del punto en el último sistema de referencia: ");
        double[] punto = new double[4]; // Arreglo para almacenar el punto
        System.out.print("x: ");
        punto[0] = scanner.nextDouble();
        System.out.print("y: ");
        punto[1] = scanner.nextDouble();
        System.out.print("z: ");
        punto[2] = scanner.nextDouble();
        punto[3] = 1; // Agrega coordenada homogénea para multiplicación

        // Calcular el punto respecto al origen manualmente (multiplicación matriz 4x4 por vector 4x1)
        double[] puntoOrigen = new double[4]; // Arreglo para almacenar el punto respecto al origen

        for (int row = 0; row < 4; row++) {
            puntoOrigen[row] = 0; // Inicializa el punto respecto al origen en cero
            for (int col = 0; col < 4; col++) {
                puntoOrigen[row] += matrizGlobal[row][col] * punto[col]; // Suma los productos para calcular el nuevo punto
            }
        }

        // Imprimir el resultado con redondeo
        System.out.println("\nEl punto respecto al origen es: ");
        System.out.println("x: " + redondear(puntoOrigen[0], 4));
        System.out.println("y: " + redondear(puntoOrigen[1], 4));
        System.out.println("z: " + redondear(puntoOrigen[2], 4));

        scanner.close();
    }
}