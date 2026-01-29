package TAREAPATRONDAO.Dao;

import TAREAPATRONDAO.Model.Alumnos;

import java.util.List;

public interface AlumnoDao {

    List<Alumnos> getAllAlumnos();
    Alumnos getAlumnoByID(int ID);
    void saveAlumno(Alumnos Alumno);
    void deleteAlumno(Alumnos Alumno);
}
