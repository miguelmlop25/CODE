package P03_Clases.EjercicioMascota;

public class MascotaC {
    private String nombre;
    private String animal;
    private int edad;

    // Constructor
    public MascotaC(String nombrex, String animalx, int edadx){
        this.nombre = nombrex;
        this.animal = animalx;
        this.edad = edadx;
    }
    // Métodos establecer y obtener
    public void establecerNombre(String nombre){
        this.nombre = nombre;
    }
    public String obtenerNombre(){
        return this.nombre;
    }

    public void establecerAnimal(String animal){
        this.animal = animal;
    }
    public String obtenerAnimal(){
        return this.nombre;
    }

    public void establecerEdad(int edad){
        this.edad = edad;
    }
    public int obtenerEdad(){
        return  this.edad;
    }

    public String obtenerDatos(){
        return "" + nombre + "\t\t" + animal + "\t\t" + edad + "\n";
    }
}

