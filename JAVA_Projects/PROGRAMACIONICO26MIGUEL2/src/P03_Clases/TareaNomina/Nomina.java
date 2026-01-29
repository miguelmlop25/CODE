package P03_Clases.TareaNomina;

public class Nomina {
    private String nombreEmpleado;
    private int numeroid;
    private double pagoPorHora;
    private double horasTrabajadas;
    // Constructor
    public Nomina(String nombreEmpleadoN,int numeroidN, double pagoPorHoraN, double horasTrabajadasN){
        this.nombreEmpleado = nombreEmpleadoN;
        this.numeroid = numeroidN;
        this.pagoPorHora= pagoPorHoraN;
        this.horasTrabajadas=horasTrabajadasN;
    }
    public void establecerNombreEmpleado(String nombreEmpleadoN){
        this.nombreEmpleado=nombreEmpleadoN;
    }
    public String obtenerNombreEmpleado(){
        return this.nombreEmpleado;
    }
    public void establecerNumeroid(int numeroidN){
        this.numeroid=numeroidN;
    }
    public int obtenerNumeroid(){
        return this.numeroid;
    }
    public void establecerPagoPorHora(double pagoPorHoraN){
        this.pagoPorHora=pagoPorHoraN;
    }
    public double obtenerPagoPorHora(){
        return this.pagoPorHora;
    }
    public void establecerHorasTrabajadas(double horasTrabajadasN){
        this.horasTrabajadas=horasTrabajadasN;
    }
    public double obtenerHorasTrabajadas(){
        return this.horasTrabajadas;
    }
    public double obtenerSalarioBruto() {
        double salarioBruto;
        salarioBruto = (horasTrabajadas * pagoPorHora);
        return salarioBruto;
    }
    public String obtenerDatos() {
        return "" + nombreEmpleado + "\t\t\t\t\t\t\t" + numeroid + "\t\t\t\t\t\t\t" + pagoPorHora +  "\t\t\t\t\t\t" + horasTrabajadas + "\t\t\t\t\t\t" + obtenerSalarioBruto()  + "\n ";
    }
}
