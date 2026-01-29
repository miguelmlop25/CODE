package DATAACCESOBJECT.Prueba_Dao;

import DATAACCESOBJECT.DaoImpl.AlumnoDaoImpl;
import DATAACCESOBJECT.EjrcAlumno.Alumno;
import DATAACCESOBJECT.dao_interface.AlumnoDao;

public class DaoPrueba {
    public static void main(String[] args) {
        AlumnoDao alumnoDao = new AlumnoDaoImpl();

        //print alumnos
        for (Alumno alumno : alumnoDao.getAllAlumnos()) {
            System.out.println("Alumno: [ID: " + alumno.getId() + ", Nombre: " + alumno.getNom() + ", Apellido: " + alumno.getAp() + ", Direccion: " + alumno.getDir() + ", Fecha: " + alumno.getFecha() + "]");
        }

        //update alumnos
        Alumno alumno =alumnoDao.getAllAlumnos().get(1);
        alumno.setNom("Pancho");
        alumno.setAp("Perez");
        alumno.setDir("Ixtlahuaca");
        alumno.setFecha("01/01/03");
        alumnoDao.updateAlumno(alumno);

        //get the student
        alumnoDao.getAlumno(1);
        System.out.println("Alumno: [ID: " + alumno.getId() + ", Nombre: " + alumno.getNom() + ", Apellido: " + alumno.getAp() + ", Direccion: " + alumno.getDir() + ", Fecha: " + alumno.getFecha() + "]");
    }
}
