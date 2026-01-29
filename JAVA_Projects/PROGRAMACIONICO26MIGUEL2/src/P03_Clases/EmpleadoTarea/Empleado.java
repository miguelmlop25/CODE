package P03_Clases.EmpleadoTarea;

public class Empleado {
    private String nombre;
    private int idNumero;
    private String departamento;
    private String puesto;
    //
    public void establecerNombre(String nombreE){
        this.nombre=nombreE;
    }
    public String obtenerNombre(){
        return this.nombre;
    }
    //
    public void establecerIdNumero(int idNumeroE){
        this.idNumero=idNumeroE;
    }
    public int obtenerIdNumero(){
        return this.idNumero;
    }
    //
    public void establecerDepartamento(String departamentoE){
        this.departamento=departamentoE;
    }
    public String obtenerDepartamento(){
        return this.departamento;
    }
    //
    public void establecerPuesto(String puestoE){
        this.puesto=puestoE;
    }
    public String obtenerPuesto(){
        return this.puesto;
    }
    public String obtenerDatos() {
        return "Tu Nombre es: " + obtenerNombre() +
                ", Tu Número de identificación es: " + obtenerIdNumero() +
                ", Tu Departamento es: " + obtenerDepartamento() +
                ", Tu Puesto es: " + obtenerPuesto();
    }
}
