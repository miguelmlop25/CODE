package TAREAPATRONDAO.Model;

public class Alumnoss {
    private int Id;
    private int Nombre;
    private int Apellido;
    private int Direccion;
    private int Fecha;

    public Alumnoss() {
    }

    public Alumnoss(int Id, int Nombre, int Apellido, int Direccion, int Fecha) {
        this.Id = Id;
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Direccion = Direccion;
        this.Fecha = Fecha;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public int getNombre() {
        return Nombre;
    }

    public void setNombre(int Nombre) {
        this.Nombre = Nombre;
    }

    public int getApellido() {
        return Apellido;
    }

    public void setApellido(int Apellido) {
        this.Apellido = Apellido;
    }

    public int getDireccion() {
        return Direccion;
    }

    public void setDireccion(int Direccion) {
        this.Direccion = Direccion;
    }

    public int getFecha() {
        return Fecha;
    }

    public void setFecha(int Fecha) {
        this.Fecha = Fecha;
    }

}

