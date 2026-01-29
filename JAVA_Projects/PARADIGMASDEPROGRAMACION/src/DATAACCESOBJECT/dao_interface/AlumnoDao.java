package DATAACCESOBJECT.dao_interface;

import DATAACCESOBJECT.EjrcAlumno.Alumno;

import java.util.List;

public interface AlumnoDao {
    public List<Alumno> getAllAlumnos();
    public Alumno getAlumno(int id);
    public void insertAlumno(Alumno alumno);
    public void updateAlumno(Alumno alumno);
    public void deleteAlumno(Alumno alumno);
}
