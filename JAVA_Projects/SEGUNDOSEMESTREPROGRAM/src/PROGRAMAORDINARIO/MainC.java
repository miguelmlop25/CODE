package PROGRAMAORDINARIO;

import java.util.Scanner;
public class MainC {
    static CatalogoC catalogoTienda = new CatalogoC();
    static  Scanner entrada = new Scanner(System.in);

    public static void main(String[] args){
        ArchivoC archivox = new ArchivoC("DatosSobreComputadoras.txt");
        archivox.crearArchivo();
        catalogoTienda.setListaComputadoras(archivox.leerDeArchivo());
        catalogoTienda.verCatalogo();
        int opcion, indice;
        int clave;
        String marca;
        do{
            menu();
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                case 1:
                    pedirDatosComputadora();
                    archivox.escribirEnArchivo(catalogoTienda.getListaComputadoras());
                    break;
                case 2:
                    catalogoTienda.ordenarClaves();
                    catalogoTienda.verCatalogo();
                    break;
                case 3:
                    System.out.print("Ingresa la clave de la computadora a buscar: ");
                    clave = entrada.nextInt();
                    indice = catalogoTienda.buscarComputadoraPorClaveSecuencial(clave);
                    if (indice != -1) {
                        catalogoTienda.mostrarComputadora(indice);
                    } else {
                        System.out.println("No se encontró");
                    }
                    break;
                case 4:
                    System.out.println("Buscar una computadora por clave (B.Binaria");
                    catalogoTienda.ordenarClaves();
                    System.out.print("Ingresa la clave de computadora a buscar: ");
                    clave = entrada.nextInt();
                    indice = catalogoTienda.buscarComputadoraPorClaveBinaria(clave);
                    if (indice != -1) {
                        catalogoTienda.mostrarComputadora(indice);
                    } else {
                        System.out.println("No se encontró");
                    }
                    break;
                case 5:
                    System.out.println("Buscar una computadora por marca (B. Secuencial");
                    System.out.print("Ingresa el marca del computadora a buscar: ");
                    marca = entrada.nextLine();
                    indice = catalogoTienda.buscarComputadoraPorMarca(marca);
                    if (indice != -1) {
                        catalogoTienda.mostrarComputadora(indice);
                    } else {
                        System.out.println("No se encontró");
                    }
                    break;
                case 6:
                    System.out.print("Ingresa la clave del computadora a borrar: ");
                    clave = entrada.nextInt();
                    indice = catalogoTienda.buscarComputadoraPorClaveSecuencial(clave);
                    if (indice == -1) {
                        System.out.println("La clave no existe. Repite la operación");

                    } else {
                        catalogoTienda.borrarComputadora(clave);
                        System.out.println("El computadora se ha eliminado");
                        catalogoTienda.verCatalogo();
                    }
                    break;
                case 7:
                    cambiarModeloComputadora();
                    break;
                case 8:
                    System.out.println("Mostrar el total");
                    break;
                case 9:
                    System.out.println("Lista de computador ordenada por nucleoss");
                    catalogoTienda.ordenarPorNucleos();
                    catalogoTienda.verCatalogo();
                    break;
                case 10:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida, escoge otra opción");
                    break;
            }
        } while (opcion != 10);
    }

    private static void menu() {
        imprimirLinea();
        System.out.println("REPOSITORIO DE LIBROS");
        System.out.println("1.- Añadir un computadora a la lista"); // listo
        System.out.println("2.- Mostrar Lista de computadora"); // listo
        System.out.println("3.- Buscar un computadora por clave (B.Secuencial)");
        System.out.println("4.- Buscar un computadora por clave (B.Binaria)"); // listo
        System.out.println("5.- Buscar un computadora por Marca (B.Secuencial)");
        System.out.println("6.- Borrar un computadora");
        System.out.println("7.- Cambiar modelo de computadora");  // listo
        System.out.println("8.- Mostrar... nada");
        System.out.println("9.- Ordenar por nucleos"); // listo
        System.out.println("10.- Salir");
        System.out.println("Elige una opción: ");
    } //fin de menu

    public static void pedirDatosComputadora(){
        int clavex;
        int nucleosx;
        String marcax, modelox;
        double preciox;
        boolean disponiblex;

        System.out.print("Ingresa la clave computadora: ");
        clavex = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingresa marcao: ");
        marcax = entrada.nextLine();
        System.out.print("Ingresa modelo: ");
        modelox = entrada.nextLine();
        System.out.print("Ingresa nucleos: ");
        nucleosx = entrada.nextInt();
        System.out.print("Ingresa el precio: ");
        preciox = entrada.nextDouble();
        System.out.print("Ingresa si esta disponible (true/false)");
        disponiblex = entrada.nextBoolean();

        Computadora computadoraX = new Computadora(clavex, marcax, modelox, nucleosx, preciox, disponiblex);
        catalogoTienda.insertarComputadora(computadoraX);
    }
    public static void imprimirLinea(){
        System.out.println("--------------------------------------------------------------------------------------------------------------------------" +
                "--------------------------");
    }
    private static void cambiarModeloComputadora () {
        int clave, indice;
        System.out.println("Cambiar modelo");
        System.out.print("Ingresa la clave del computadora: ");
        clave = entrada.nextInt();
        indice = catalogoTienda.buscarComputadoraPorClaveSecuencial(clave);
        if (indice == -1) {
            System.out.println("La clave no existe. Repite la operación");
            System.out.println();
        } else {
            entrada.nextLine();
            System.out.println("Datos del computadora");
            catalogoTienda.mostrarComputadora(indice);
            System.out.println();
            System.out.print("Ingresa el nuevo modelo del computadora: ");
            String modeloComputadora = entrada.next();
            catalogoTienda.cambiarModeloComputadora(indice, modeloComputadora);
            System.out.println("Cambios guardados");
            System.out.println();
        }
    }
}
