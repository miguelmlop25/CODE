package TAREAPATRONDAO;

import TAREAPATRONDAO.Dao.AlumnoDao;
import TAREAPATRONDAO.DasoImpl.AlumnoDaoImpl2;
import TAREAPATRONDAO.Model.Alumnos;

public class AccesAlum {

    public static void main(String[] args) {

        AlumnoDao bookDao = new AlumnoDaoImpl2();

        for (Alumnos book : bookDao.getAllAlumnos()) {
            System.out.println("Book ISBN : " + book.getAlumnoName());
        }

        //update student
        Alumnos book = bookDao.getAllAlumnos().get(1);
        book.setAlumnoName("Algorithms");
        bookDao.saveAlumno(book);
    }
}
