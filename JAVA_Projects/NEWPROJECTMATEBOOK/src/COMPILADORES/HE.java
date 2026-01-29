package COMPILADORES;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;

public class HE {
    public static void main(String[] args) {
        String fileName = "archivo.txt"; // Cambia esto por el nombre del archivo que deseas analizar
        HashSet<String> palabrasReservadas = new HashSet<>();
        palabrasReservadas.add("int");
        palabrasReservadas.add("double");
        palabrasReservadas.add("float");
        palabrasReservadas.add("if");
        palabrasReservadas.add("else");
        // Agrega más palabras reservadas según tu necesidad

        HashSet<String> operadoresLogicos = new HashSet<>();
        operadoresLogicos.add("==");
        operadoresLogicos.add("!=");
        operadoresLogicos.add(">");
        operadoresLogicos.add("<");
        operadoresLogicos.add(">=");
        operadoresLogicos.add("<=");
        // Agrega más operadores lógicos según tu necesidad

        HashSet<String> operadoresMatematicos = new HashSet<>();
        operadoresMatematicos.add("+");
        operadoresMatematicos.add("-");
        operadoresMatematicos.add("*");
        operadoresMatematicos.add("/");
        operadoresMatematicos.add("%");
        // Agrega más operadores matemáticos según tu necesidad

        HashSet<String> palabrasEncontradas = new HashSet<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] palabras = line.split("\\s+");
                for (String palabra : palabras) {
                    if (palabrasReservadas.contains(palabra)) {
                        palabrasEncontradas.add("Palabra reservada: " + palabra);
                    } else if (operadoresLogicos.contains(palabra)) {
                        palabrasEncontradas.add("Operador lógico: " + palabra);
                    } else if (operadoresMatematicos.contains(palabra)) {
                        palabrasEncontradas.add("Operador matemático: " + palabra);
                    } else {
                        palabrasEncontradas.add("Variable: " + palabra);
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Imprimir palabras encontradas
        for (String palabra : palabrasEncontradas) {
            System.out.println(palabra);
        }
    }
}