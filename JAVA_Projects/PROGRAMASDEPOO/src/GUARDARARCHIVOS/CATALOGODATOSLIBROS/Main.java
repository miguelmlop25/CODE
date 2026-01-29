package GUARDARARCHIVOS.CATALOGODATOSLIBROS;

//aqui si se guardan los datos

import java.util.Scanner;
public class Main {
    static Catalogo catalogoTienda = new Catalogo();
    static  Scanner entrada = new Scanner(System.in);

    public static void main(String[] args){
        Archivo archivox = new Archivo("DatosSobreLibros.txt");
        archivox.crearArchivo();
        catalogoTienda.setListaLibros(archivox.leerDeArchivo());
        catalogoTienda.verCatalogo();
        int opcion, indice;
        int clave;
        String nombreLibro;
        do{
            menu();
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                case 1:
                    pedirDatosLibro();
                    archivox.escribirEnArchivo(catalogoTienda.getListaLibros());
                    break;
                case 2:
                    catalogoTienda.ordenarClaves();
                    catalogoTienda.verCatalogo();
                    break;
                case 3:
                    System.out.print("Ingresa la clave del libro a buscar: ");
                    clave = entrada.nextInt();
                    indice = catalogoTienda.buscarLibroPorClaveSecuencial(clave);
                    if (indice != -1) {
                        catalogoTienda.mostrarLibro(indice);
                    } else {
                        System.out.println("No se encontró");
                    }
                    break;
                case 4:
                    System.out.println("Buscar un libro por clave (B.Binaria");
                    catalogoTienda.ordenarClaves();
                    System.out.print("Ingresa la clave del libro a buscar: ");
                    clave = entrada.nextInt();
                    indice = catalogoTienda.buscarLibroPorClaveBinaria(clave);
                    if (indice != -1) {
                        catalogoTienda.mostrarLibro(indice);
                    } else {
                        System.out.println("No se encontró");
                    }
                    break;
                case 5:
                    System.out.println("Buscar un Libro por nombre (B. Secuencial");
                    System.out.print("Ingresa el nombre del libro a buscar: ");
                    nombreLibro = entrada.nextLine();
                    indice = catalogoTienda.buscarLibroPorNombre(nombreLibro);
                    if (indice != -1) {
                        catalogoTienda.mostrarLibro(indice);
                    } else {
                        System.out.println("No se encontró");
                    }
                    break;
                case 6:
                    System.out.print("Ingresa la clave del libro a borrar: ");
                    clave = entrada.nextInt();
                    indice = catalogoTienda.buscarLibroPorClaveSecuencial(clave);
                    if (indice == -1) {
                        System.out.println("La clave no existe. Repite la operación");

                    } else {
                        catalogoTienda.borrarlibro(clave);
                        System.out.println("El libro se ha eliminado");
                        catalogoTienda.verCatalogo();
                    }
                    break;
                case 7:
                    cambiarPrecioLibro();
                    break;
                case 8:
                    System.out.println("Mostrar el total");
                    catalogoTienda.mostrarTotal();
                    break;
                case 9:
                    System.out.println("Lista de libros ordenada por precios");
                    catalogoTienda.ordenarPorPrecios();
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
        System.out.println("1.- Añadir un Libro a la lista");
        System.out.println("2.- Mostrar Lista de Libros");
        System.out.println("3.- Buscar un libro por clave (B.Secuencial)");
        System.out.println("4.- Buscar un libro por clave (B.Binaria)");
        System.out.println("5.- Buscar un libro por Titulo (B.Secuencial)");
        System.out.println("6.- Borrar un libro");
        System.out.println("7.- Cambiar precio de un libro");
        System.out.println("8.- Mostrar el total de todo el inventario");
        System.out.println("9.- Ordenar por precios");
        System.out.println("10.- Salir");
        System.out.println("Elige una opción: ");
    } //fin de menu

    public static void pedirDatosLibro(){
        int clavex;
        int cantidadx;
        String nombreLibrox, nombreAutorx, editorialx;
        double preciox;
        System.out.print("Ingresa la clave del libro: ");
        clavex = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingresa el titulo del libro: ");
        nombreLibrox = entrada.nextLine();
        System.out.print("Ingresa el nombre del autor: ");
        nombreAutorx = entrada.nextLine();
        System.out.print("Ingresa la editorial: ");
        editorialx = entrada.nextLine();
        System.out.print("Ingresa la cantidad de libros: ");
        cantidadx = entrada.nextInt();
        System.out.print("Ingresa el precio del libro: ");
        preciox = entrada.nextDouble();

        Libro libroX = new Libro(clavex, nombreLibrox, nombreAutorx, cantidadx, editorialx, preciox);
        catalogoTienda.insertarLibro(libroX);
    }
    public static void imprimirLinea(){
        System.out.println("--------------------------------------------------------------------------------------------------------------------------" +
                "-------------------");
    }
    private static void cambiarPrecioLibro () {
        int clave, indice;
        System.out.println("Cambiar precio");
        System.out.print("Ingresa la clave del libro: ");
        clave = entrada.nextInt();
        indice = catalogoTienda.buscarLibroPorClaveSecuencial(clave);
        if (indice == -1) {
            System.out.println("La clave no existe. Repite la operación");
            System.out.println();
        } else {
            entrada.nextLine();
            System.out.println("Datos del libro");
            catalogoTienda.mostrarLibro(indice);
            System.out.println();
            System.out.print("Ingresa el nuevo precio del libro: ");
            Double precioLibro = entrada.nextDouble();
            catalogoTienda.cambiarPrecioLibro(indice, precioLibro);
            System.out.println("Cambios guardados");
            System.out.println();
        }
    }
}
