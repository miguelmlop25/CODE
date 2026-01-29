package P03_Clases.P03_ClasesyObjetos;   //Estudiante.java
//Clase estudiante que almacena el nombre y promedio de un estudiante
public class Estudiante
{
    private String nombre;
    private double promedio;

    // el constructor inicializa las variables de instancia
    public Estudiante(String nombre, double promedio)
    {
        this.nombre = nombre;

        // valida que promedio ses > 0.0 y <= 100.0; de lo contario,
        // mantiene el valor predetermindado de la variable de la instacia promedio (0.0)
        if (promedio > 0.0)
            if (promedio <= 100.0)
                this.promedio = promedio; //asigna la variable de instancia
    }

    // establece el nombre del estudiante
    public void establecerNombre(String nombre)
    {
        this.nombre = nombre;
    }

    // recupera el nombre del Estudiantes
    public String obtenerNombre()
    {
        return nombre;
    }

    // establece el promedio del estudiante
    public void establecerPromedio(double promedio)
    {
        // valida que el promedio sea > 0.0 y <= 100.0; de lo contrario
        // mantiene el valor actual de la variable de instancia promedio
        if (promedio > 0.0)
            if (promedio <= 100.0)
                this.promedio = promedio; // asigna la variable de instancia
    }

    // recupera el promedio del Estudiante
    public double obtenerPromedio()
    {
        return promedio;
    }

    // determina y devuelve la calificación en letras del Estudiante
    public String obtenerCalificacionEstudiante() {
        String calificacionEstudiante = ""; // se inicia con objeto String vacio

        if (promedio >= 90.0) {
            calificacionEstudiante = "A";
        } else if (promedio >= 80.0) {
            calificacionEstudiante = "B";
        } else if (promedio >= 70.0) {
            calificacionEstudiante = "C";
        } else if (promedio >= 60.0) {
            calificacionEstudiante = "D";
        } else {
            calificacionEstudiante = "F";
        }
        return calificacionEstudiante;
    }
} //fin de la clase Estudiante

