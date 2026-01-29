package TAREAPATRONDAO.DasoImpl;

import TAREAPATRONDAO.Dao.AlumnoDao;
import TAREAPATRONDAO.Model.Alumnos;

import java.util.ArrayList;
import java.util.List;

public class AlumnoDaoImpl2 implements AlumnoDao {

    //list is working as a database
    private List<Alumnos> alumnos;

    public AlumnoDaoImpl2() {
        alumnos = new ArrayList<>();
        alumnos.add(new Alumnos(1, "Java"));
        alumnos.add(new Alumnos(2, "Python"));
        alumnos.add(new Alumnos(3, "Android"));
    }

    @Override
    public List<Alumnos> getAllAlumnos() {
        return alumnos;
    }

    public Alumnos getAlumnoByIsbn(int isbn) {
        return alumnos.get(isbn);
    }

    @Override
    public void saveAlumno(Alumnos alumno) {
        alumnos.add(alumno);
    }

    @Override
    public void deleteAlumno(Alumnos alumno) {
        alumnos.remove(alumno);
    }

    @Override
    public Alumnos getAlumnoByID(int ID) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
