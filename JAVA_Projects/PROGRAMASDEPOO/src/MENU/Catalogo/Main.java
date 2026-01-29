package MENU.Catalogo;

import java.util.Scanner;
//AQUI NO SE GUARDAN LOS REGISTROS
public class Main {
    static Catalogo catalogoTienda = new Catalogo();
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        catalogoTienda.verCatalogo();
        int opcion, indice;
        int clave;
        String nombreArticulo;
        do {
            menu();
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                case 1:
                    pedirDatosArticulo();
                    break;
                case 2:
                    catalogoTienda.verCatalogo();
                    break;
                case 3:
                    System.out.print("Dame la clave del articulo a borrar: ");
                    clave = entrada.nextInt();
                    indice = catalogoTienda.buscarArticuloPorclaveSecuencial(clave);
                    if (indice == -1) {
                        System.out.println("La clave no existe. Repite la operación");
                    } else {
                        catalogoTienda.borrarArticulo(clave);
                        System.out.println("El articulo se ha eliminado");
                        catalogoTienda.verCatalogo();
                    }
                    break;
                case 4:
                    System.out.println("Saliendo....");
                    break;
                default:
                    System.out.println("No valido");
                    break;
            }//Fin del swich
        } while (opcion != 4);
    }
    private static void menu() {
        imprimirLinea();
        System.out.println("MENU");
        System.out.println("1.- Añadir un Articulo a la lista");
        System.out.println("2.- Mostrar Lista de Articulos");
        System.out.println("3.- Borrar un articulo");
        System.out.println("4.- Salir");
        System.out.print("Elige tu opción: ");
    } // fin de menu

    public static void pedirDatosArticulo() {
        int clavex;
        String nombreArticulox;
        double preciox;
        System.out.print("'Dame la clave del articulo: ");
        clavex = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Dame el nombre del articulo: ");
        nombreArticulox = entrada.nextLine();
        System.out.print("Dame el precio del articulo: ");
        preciox = entrada.nextDouble();

        Articulo articuloX = new Articulo(clavex, nombreArticulox, preciox);
        catalogoTienda.insertarArticulo(articuloX);
    }
    public static void imprimirLinea() {
        System.out.println("---------------------------------------------------------------" +
                "---------------------------");
    }
}

