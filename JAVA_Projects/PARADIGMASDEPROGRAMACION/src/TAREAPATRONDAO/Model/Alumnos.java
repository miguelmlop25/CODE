package TAREAPATRONDAO.Model;

public class Alumnos {

    public int getIsbn() {
        return isbn;
    }

    public String getAlumnoName() {
        return alumnoName;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public void setAlumnoName(String bookName) {
        this.alumnoName = alumnoName;
    }

    private int isbn;
    private String alumnoName;

    public Alumnos() {
    }

    public Alumnos(int isbn, String alumnoName) {
        this.isbn = isbn;
        this.alumnoName = alumnoName;
    }

    // getter setter methods
}

