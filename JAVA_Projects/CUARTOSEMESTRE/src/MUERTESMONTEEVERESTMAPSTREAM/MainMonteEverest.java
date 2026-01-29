package MUERTESMONTEEVERESTMAPSTREAM;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainMonteEverest {
    public static void main(String[] args) {
        // Recuperar los datos de un archivo de texto
        ArchivoMonteEverest archivox = new ArchivoMonteEverest("muertes_everest.txt");
        archivox.crearArchivo();
        List<MonteEverest> monte = archivox.leerDeArchivo();
        //monte.forEach(System.out::println);
        imprimirRenglon();


        imprimirEncabezado();
        // Agrupar a las personas por nacionalidad
        System.out.println("Muertes en el monte Everest agrupado por nacionalidad");
        Map<String, List<MonteEverest>> agrupadoPorNacionalidad =
                monte.stream()
                        .collect(Collectors.groupingBy(MonteEverest::getNacionalidad));
        agrupadoPorNacionalidad.forEach(
                (nacionalidad, monteeverestNacionalidad) -> {
                    System.out.println(nacionalidad);
                    monteeverestNacionalidad
                            .stream().limit(5)
                            .forEach(monteEverest -> System.out.printf(" %s%n", monteEverest.toString())
                    );
                }
        );
        imprimirRenglon();


        // Agrupar a las personas por causa de muerte
        System.out.println("Personas agrupadas por causa de muerte");
        Map<String, List<MonteEverest>> agrupadoPorCausaMuerte =
                monte.stream()
                        .collect(Collectors.groupingBy(MonteEverest::getCausaMuerte));
        agrupadoPorCausaMuerte.forEach(
                (causaMuerte, monteCausaMuerte) -> {
                    System.out.println(causaMuerte);
                    monteCausaMuerte
                            .stream().limit(5)
                            .forEach(monteEverest -> System.out.printf(" %s%n", monteEverest.toString())
                            );
                }
        );
        imprimirRenglon();


        // Agrupar a las personas por ubicación
        System.out.println("Personas agrupadas por ubicacion");
        Map<String, List<MonteEverest>> agrupadoPorUbicacion =
                monte.stream()
                        .collect(Collectors.groupingBy(MonteEverest::getUbicacion));
        agrupadoPorUbicacion.forEach(
                (ubicacion, monteubicacion) -> {
                    System.out.println(ubicacion);
                    monteubicacion
                            .stream().limit(5)
                            .forEach(monteEverest -> System.out.printf(" %s%n", monteEverest.toString())
                            );
                }
        );
        imprimirRenglon();

    }

    public static void imprimirRenglon() {
        System.out.println();
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }

    public static void imprimirEncabezado() {
        System.out.printf("%-30s %-30s %-20s %-40s %-25s %-30s%n", "Nombre", "Fecha de Nacimiento",
                "Edad", "Expedición", "Nacionalidad", "Causa de Muerte");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
}