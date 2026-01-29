package PREDICADOS;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;
public class PredicadosMonteEverest {
    public static void main(String[] args) {
        ArchivoMonteEverest archivox = new ArchivoMonteEverest("muertes_everest.txt");
        archivox.crearArchivo();
        List<MonteEverest> listaEverest = archivox.leerDeArchivo();

        personasUnitedKingdom(listaEverest);
        personas18Y21(listaEverest);
        personasNoMenores50(listaEverest);
        personas25AñosOMexicanos(listaEverest);
        causaMuerteInicialLetra(listaEverest);
        causaMuerteOrdenAscendente(listaEverest);
    }


    // Mostrar nombre y nacionalidad de aquellas personas que pertenezcan a United Kingdom. (nacionalidad)
    public static void personasUnitedKingdom(List<MonteEverest> listaEverest) {
        System.out.println("Personas que pertenecen a United Kingdom");
        Predicate<MonteEverest> personasUnitedKingdom = p ->
                p.getNacionalidad().equals("United Kingdom");
        listaEverest.parallelStream().filter(personasUnitedKingdom);
        System.out.printf("%-22s%-20s\n", "Nombre", "Nacionalidad");
        imprimirRenglon();
        listaEverest.parallelStream()
                .filter(personasUnitedKingdom)
                .sorted(Comparator.comparing(MonteEverest::getNombre))
                .map(p -> String.format("%-22s%-20s", p.getNombre(),
                        p.getNacionalidad()))
                .forEach(System.out::println);
        imprimirRenglon();
    }


    // Mostrar nombre y edad de aquellas personas cuya edad esté entre 18 y 21
    public static void personas18Y21(List<MonteEverest> listaEverest) {
        System.out.println("Personas cuya edad está entre 18 y 21");
        Predicate<MonteEverest> edadMayorIgual18 = p -> p.getEdad() >= 18;
        Predicate<MonteEverest> edadMenorIgual21 = p -> p.getEdad() <= 21;
        Predicate<MonteEverest> edadEntre18y21 =
                edadMayorIgual18.and(edadMenorIgual21);
        System.out.printf("%-20s%-20s\n", "Nombre", "Edad");
        imprimirRenglon();
        listaEverest.parallelStream()
                .filter(edadEntre18y21)
                .forEach(p -> System.out.printf("%-20s%-12s\n",
                        p.getNombre().
                                substring(0, Math.min(p.getNombre().length(),
                                        16)), p.getEdad(), p.getEdad()));
        imprimirRenglon();
    }

    // Mostrar nombre y edad de las personas que no sean menores a los 50 años
    public static void personasNoMenores50(List<MonteEverest> listaEverest) {
        System.out.println("Personas que no son menores de 50 años");
        Predicate<MonteEverest> edadMenores50 = p -> p.getEdad() < 50;
        System.out.printf("%-20s%-20s\n", "Nombre", "Edad");
        imprimirRenglon();
        listaEverest.parallelStream().filter(edadMenores50.negate())
                .forEach(p -> System.out.printf("%-20s%-12s\n",
                        p.getNombre().
                                substring(0, Math.min(p.getNombre().length(),
                                        16)), p.getEdad(), p.getEdad()));
        imprimirRenglon();
    }

    // Mostrar nombre, edad y nacionalidad de las personas que tengan 25 años o que sean de nacionalidad
    //mexicana (Mexican)
    public static void personas25AñosOMexicanos(List<MonteEverest> listaEverest) {
        System.out.println("Personas de 25 años o personas con nacionalidad mwxicana");
        Predicate<MonteEverest> personas25Años = p -> p.getEdad() == 25;
        Predicate<MonteEverest> personasMexicanas = p ->
                p.getNacionalidad().equals("Mexican");
        Predicate<MonteEverest> personasMayor25Mexicanas =
                personas25Años.or(personasMexicanas);
        System.out.printf("%-20s%-12s%-20s\n", "Nombre", "Edad",
                "Nacionalidad");
        imprimirRenglon();

        listaEverest.parallelStream().filter(personasMayor25Mexicanas).forEach(p
                -> System.out.printf("%-20s%-12s%-20s\n", p.getNombre()
                        .substring(0, Math.min(p.getNombre().length(), 16)),
                p.getEdad(), p.getNacionalidad()));
        imprimirRenglon();
    }

    // Pedir una letra. Mostrar nombre y causa de muerte de las personas cuyos nombres empiecen con esa
    //letra.
    public static void causaMuerteInicialLetra(List<MonteEverest> listaEverest) {
        System.out.println("Nombre y causa de muerte de personas cuyos nombres empiecen con la letra ingresada");
                Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresar una letra: ");
        String letra = scanner.nextLine().toUpperCase();
        Predicate<MonteEverest> empiezaConLetra = p ->
                p.getNombre().toUpperCase().startsWith(letra);
        System.out.printf("%-22s%-30s\n", "Nombre", "Causa de muerte");
        imprimirRenglon();
        listaEverest.parallelStream()
                .filter(empiezaConLetra)
                .forEach(p -> System.out.printf("%-22s%-30s\n",
                        p.getNombre()
                                .substring(0, Math.min(p.getNombre().length(),
                                        16)), p.getCausaMuerte()));
        imprimirRenglon();
    }

    // 6) Mostrar nombre y causa de muerte de todas las personas en orden ascendente según causa de muerte.
    public static void causaMuerteOrdenAscendente(List<MonteEverest> listaEverest) {
        System.out.println("Causa de muerte de personas ordenadas de manera ascendente");
                System.out.printf("%-22s%-30s\n", "Nombre", "Causa de muerte");
        imprimirRenglon();
        listaEverest.stream()
                .sorted(Comparator.comparing(MonteEverest::getCausaMuerte))
                .forEach(p -> System.out.printf("%-22s%-20s\n",
                        p.getNombre().
                                substring(0, Math.min(p.getNombre().length(),
                                        16)), p.getCausaMuerte()));
        imprimirRenglon();
    }
    public static void imprimirRenglon() {
        System.out.println("-------------------------------------------------------------------------");
    }
}



