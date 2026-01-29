package CODIG;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class CodeAnalyzer {

    public static void main(String[] args) {
        String filename = "C:/Users/migue/IdeaProjects/NEWPROJECTMATEBOOK/src/HERIBERTO/Main.java"; // Nombre del archivo a analizar
        analyzeCode(filename);
    }

    public static void analyzeCode(String filename) {
        Set<String> keywords = new HashSet<>();
        // Agrega palabras reservadas a la lista
        keywords.add("if");
        keywords.add("else");
        // Agrega más palabras reservadas según sea necesario

        Set<String> symbols = new HashSet<>();
        // Agrega símbolos a la lista
        symbols.add("{");
        symbols.add("}");
        // Agrega más símbolos según sea necesario

        Set<String> logicalOperators = new HashSet<>();
        // Agrega operadores lógicos a la lista
        logicalOperators.add("&&");
        logicalOperators.add("||");
        // Agrega más operadores lógicos según sea necesario

        Set<String> mathematicalOperators = new HashSet<>();
        // Agrega operadores matemáticos a la lista
        mathematicalOperators.add("+");
        mathematicalOperators.add("-");
        mathematicalOperators.add("*");
        mathematicalOperators.add("/");
        // Agrega más operadores matemáticos según sea necesario

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split("\\s+"); // Dividir la línea en tokens separados por espacios
                for (String token : tokens) {
                    if (keywords.contains(token)) {
                        System.out.println("Palabra reservada encontrada: " + token);
                    } else if (symbols.contains(token)) {
                        System.out.println("Símbolo encontrado: " + token);
                    } else if (logicalOperators.contains(token)) {
                        System.out.println("Operador lógico encontrado: " + token);
                    } else if (mathematicalOperators.contains(token)) {
                        System.out.println("Operador matemático encontrado: " + token);
                    }
                    // Agrega más condiciones según sea necesario para identificar otros elementos del código
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
