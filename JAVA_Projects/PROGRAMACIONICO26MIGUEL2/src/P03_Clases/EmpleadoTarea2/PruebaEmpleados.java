package P03_Clases.EmpleadoTarea2;

public class PruebaEmpleados {
    public static void main(String[] args) {

        Empleados e1=new Empleados();
        e1.establecerNombre("Susan Meyers");
        e1.establecerIdNumero(47899);
        e1.establecerDepartamento("Contabilidad");
        e1.establecerPosicion("Vicepresidente");
        System.out.println(e1.obtenerDatos());

        System.out.println("-------------------------------------------------");

        Empleados e2=new Empleados();
        e2.establecerNombre("Mark Jones");
        e2.establecerIdNumero(39119);
        e2.establecerDepartamento("TI");
        e2.establecerPosicion("Programador");
        System.out.println(e2.obtenerDatos());

        System.out.println("------------------------------------------------");

        Empleados e3=new Empleados();
        e3.establecerNombre("Joy Rogers");
        e3.establecerIdNumero(81774);
        e3.establecerDepartamento("Fabricación");
        e3.establecerPosicion("Ingeniero");
        System.out.println(e3.obtenerDatos());
    }
}