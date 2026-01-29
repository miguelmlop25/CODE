package P05_TAREA.Poblacion;

public class Población {
    private int numeroInicialOrg;
    private int aumentoPorcentajeDiario;
    private int numeroDeDias;

    public Población(int numeroInicialOrg1, int aumentoPorcentajeDiario1, int numeroDeDias1) {
      this.numeroInicialOrg = numeroInicialOrg1;
      this.aumentoPorcentajeDiario = aumentoPorcentajeDiario1;
      this.numeroDeDias = numeroDeDias1;
    }
    public int obtenerPoblacionTotal(){
    return  numeroInicialOrg + (aumentoPorcentajeDiario * numeroInicialOrg / 100);
    }
}
