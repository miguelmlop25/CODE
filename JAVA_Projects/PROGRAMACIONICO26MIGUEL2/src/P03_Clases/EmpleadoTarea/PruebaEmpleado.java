package P03_Clases.EmpleadoTarea;

public class PruebaEmpleado {
    public static void main(String[] args) {

        Empleado e1=new Empleado();
        e1.establecerNombre("Susana Montes");
        e1.establecerIdNumero(47899);
        e1.establecerDepartamento("Contabilidad");
        e1.establecerPuesto("Vicepresidente");
        System.out.println(e1.obtenerDatos());
        System.out.println("---------------------------------------------------------------------");

        Empleado e2=new Empleado();
        e2.establecerNombre("Marco Antonio Juárez");
        e2.establecerIdNumero(39119);
        e2.establecerDepartamento("TI");
        e2.establecerPuesto("Programador");
        System.out.println(e2.obtenerDatos());
        System.out.println("---------------------------------------------------------------------");

        Empleado e3=new Empleado();
        e3.establecerNombre("Patricia De la O");
        e3.establecerIdNumero(81774);
        e3.establecerDepartamento("Fabricación");
        e3.establecerPuesto("Ingeniero");
        System.out.println(e3.obtenerDatos());
    }
}