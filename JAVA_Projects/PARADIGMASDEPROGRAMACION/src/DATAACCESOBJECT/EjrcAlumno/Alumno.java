package DATAACCESOBJECT.EjrcAlumno;

public class Alumno {
    private int id;
    private String nom;
    private String ap;
    private String dir;
    private String fecha;

    public Alumno(int id, String nom, String ap, String dir, String fecha) {
        this.id = id;
        this.nom = nom;
        this.ap = ap;
        this.dir = dir;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAp() {
        return ap;
    }

    public void setAp(String ap) {
        this.ap = ap;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
