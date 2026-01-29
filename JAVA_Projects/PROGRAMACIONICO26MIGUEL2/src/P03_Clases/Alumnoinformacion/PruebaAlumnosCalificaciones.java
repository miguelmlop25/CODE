package P03_Clases.Alumnoinformacion;

public class PruebaAlumnosCalificaciones {
    public static void main(String[] args) {
        Alumno alumno1 = new Alumno();
        alumno1.establecerNoCuenta("20103601");
        alumno1.establecerNombre("Juan Pérez");
        alumno1.establecerAsignatura("Programación I");
        alumno1.establecerParciales(10.0, 1.5);
        System.out.println(alumno1.obtenerDatos());
        System.out.println("-----------------------------------------");
        // crear otra instancia que se llame alumno 2
        Alumno alumno2=new Alumno();
        alumno2.establecerNoCuenta("20103602");
        alumno2.establecerNombre("María López");
        alumno2.establecerAsignatura("Programacion I");
        alumno2.establecerParciales(8.0, 8.5);
        System.out.println(alumno2.obtenerDatos());

        // Ejercicio crear otros 2 alumnos y 2 alumnas

        Alumno alumno3=new Alumno();
        alumno3.establecerNoCuenta("20103603");
        alumno3.establecerNombre("Luis Gonzales");
        alumno3.establecerAsignatura("Programacion I");
        alumno3.establecerParciales(10.0, 8.0);
        System.out.println(alumno3.obtenerDatos());

        Alumno alumno4=new Alumno();
        alumno4.establecerNoCuenta("20103604");
        alumno4.establecerNombre("Jair Flores");
        alumno4.establecerAsignatura("Programacion I");
        alumno4.establecerParciales(8.5, 7.5);
        System.out.println(alumno4.obtenerDatos());

        Alumno alumno5=new Alumno();
        alumno5.establecerNoCuenta("20103605");
        alumno5.establecerNombre("Sofia Hernandez");
        alumno5.establecerAsignatura("Programacion I");
        alumno5.establecerParciales(7.0, 9.5);
        System.out.println(alumno5.obtenerDatos());

        Alumno alumno6=new Alumno();
        alumno6.establecerNoCuenta("20103606");
        alumno6.establecerNombre("Itzel Sanchez");
        alumno6.establecerAsignatura("Programacion I");
        alumno6.establecerParciales(9.0, 8.0);
        System.out.println(alumno6.obtenerDatos());

    }
}