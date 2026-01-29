package P03_Clases.P03_ClasesyObjetos;

// Crea y prueba objetos Estudiante
public class PruebaEstudiante {
    public static void main(String[] args) {
        Estudiante cuenta1=new Estudiante("Jane Green", 93.5);
        Estudiante cuenta2=new Estudiante("Miguel Monroy", 72.75);
        System.out.printf("La calificacion en letra de %s es %s%n",
                cuenta1.obtenerNombre(), cuenta1.obtenerCalificacionEstudiante());
        System.out.printf("La calificacion en letra de %s es %s%n",
                cuenta2.obtenerNombre(), cuenta2.obtenerCalificacionEstudiante());
    }
} //fin EstudiantePrueba
