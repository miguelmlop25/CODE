package P03_Clases.EmpleadoTarea2;

public class Empleados {
    private String nombre;
    private int idNumero;
    private String departamento;
    private String posicion;
    //
    public void establecerNombre(String nombreE){
        this.nombre=nombreE;
    }
    //
    public void establecerIdNumero(int idNumeroE){
        this.idNumero=idNumeroE;
    }
    //
    public void establecerDepartamento(String departamentoE){
        this.departamento=departamentoE;
    }
    //
    public void establecerPosicion(String posicionE){
        this.posicion=posicionE;
    }
    public String obtenerDatos() {
        return "Tu Nombre es: " + this.nombre +
                ", Tu Numero de identificación es: " + this.idNumero +
                ", Tu Departamento es: " + this.departamento +
                ", Tu Puesto es: " + this.posicion;
    }
}