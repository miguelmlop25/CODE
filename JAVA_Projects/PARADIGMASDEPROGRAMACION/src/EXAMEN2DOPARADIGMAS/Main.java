package EXAMEN2DOPARADIGMAS;


public class Main {
    public static void main(String[]args){
        Producto P1 =new Producto("21/07/21", "1020");
        ProductoCongelado PC1 = new ProductoCongelado("09/09/22", "2019", "10/10/21", "Mexico");
        ProductoFresco PF1 = new ProductoFresco("12/10/23", "3010", "2190", "China");
        ProductoRefrigerado PR1 = new ProductoRefrigerado("12/12/23","4010","206010", "09/12/22", "25", "Mexico");

        System.out.println("MIGUEL MONROY LOPEZ");
        System.out.println("------------------------");
        System.out.println("PRODUCTO");
        P1.mostrarInfoProducto();
        System.out.println("------------------------");
        System.out.println("PRODUCTO CONGELADO");
        PC1.imprimirDatos();
        System.out.println("------------------------");
        System.out.println("PRODUCTO FRESCO");
        PF1.imprimirDatos();
        System.out.println("------------------------");
        System.out.println("PRODUCTO REFRIGERADO");
        PR1.imprimirDatos();
        System.out.println("------------------------");
    }
}