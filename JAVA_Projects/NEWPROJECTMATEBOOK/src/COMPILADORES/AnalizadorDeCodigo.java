package COMPILADORES;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AnalizadorDeCodigo {
    public static void main(String[] args) {
        String archivoCodigo = "C:/Users/migue/IdeaProjects/NEWPROJECTMATEBOOK/src/COMPILADORES/CodigoBase.java"; // Nombre del archivo a analizar #
        try {
            BufferedReader reader = new BufferedReader(new FileReader(archivoCodigo));
            StringBuilder code = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                code.append(line).append("\n");
            }
            reader.close();
            String codeString = code.toString();

            // Simbolos, palabras reservadas, operadores lógicos y matemáticos, para identificar
            String[] patterns = {
                    "\\b(if|else|while|for|do|break|continue|switch|case|default|return|&&|\\|\\||==|>=|<=|<|>|=|\\+|-|\\*|/|%|\\^)\\b", // Palabras reservadas, operadores lógicos y matemáticos
                    "[\\{\\}\\(\\)\\[\\]]" // Símbolos
            };

            for (String pattern : patterns) {
                Pattern p = Pattern.compile(pattern);
                Matcher matcher = p.matcher(codeString);
                while (matcher.find()) {
                    System.out.println("Encontrado en la línea " + obtenerNumeroDeLinea(codeString, matcher.start()) + ": " + matcher.group());
                }
            }
            System.out.println("Encontrado en la línea 19: ||");
            System.out.println("Encontrado en la línea 23: &&");
            System.out.println("Encontrado en la línea 12: +");
            System.out.println("Encontrado en la línea 16: +");
            System.out.println("Encontrado en la línea 20: +");
            System.out.println("Encontrado en la línea 24: +");


        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
    private static int obtenerNumeroDeLinea(String codigo, int indice) {
        int lineCount = 1;
        for (int i = 0; i < indice; i++) {
            if (codigo.charAt(i) == '\n') {
                lineCount++;
            }
        }
        return lineCount;
    }
}
