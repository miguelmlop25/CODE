package DATAACCESOBJECT.DaoImpl;

import DATAACCESOBJECT.EjrcAlumno.Alumno;
import DATAACCESOBJECT.dao_interface.AlumnoDao;

import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AlumnoDaoImpl extends conexion implements AlumnoDao {
    List<Alumno> alumnos;
    String id, nom, ap, dir, fecha, nvac;

    public AlumnoDaoImpl(){
        alumnos = new ArrayList<Alumno>();
        Alumno alumno1 = new Alumno(0,"Miguel", "Monroy","Jocotitl{an", "25/03/03");
        Alumno alumno2 = new Alumno(1,"Juan","Perez","Atlacomulco","05/05/03");
        Alumno alumno3 = new Alumno(2,"Mig","Lopez","Toluca","30/11/03");
        alumnos.add(alumno1);
        alumnos.add(alumno2);
        alumnos.add(alumno3);
    }
    @Override
    public List<Alumno> getAllAlumnos() {
        return alumnos;
    }
    @Override
    public Alumno getAlumno(int id) {
        return alumnos.get(id);
    }

    @Override
    public void insertAlumno(Alumno alumno) {
        conexion op=new conexion();
        Connection cn=null;
        PreparedStatement ps=null;
        try {
            cn=op.obtenerConexion();
            String query="Insert into Alumnos values (?,?,?,?,?)";
            ps=cn.prepareStatement(query);
            ps.setString(1, id);
            ps.setString(2, nom);
            ps.setString(3, ap);
            ps.setString(4, dir);
            ps.setString(5, fecha);
            ps.executeUpdate();
            System.out.println("Registro Correcto ");
            JOptionPane.showMessageDialog(null, "Registro Agregado");

        }catch(SQLException e){
            System.out.println("Error de registro");
            e.printStackTrace();
        }
        return;
    }

    @Override
    public void updateAlumno(Alumno alumno) {
        conexion conexion=new conexion();
        Connection cn=null;
        PreparedStatement ps=null;
        try {
            cn=conexion.obtenerConexion();
            String query="Update Alumnos set Nombre=? , Apellido=? , Domicilio=? , Fecha_Nacimiento=? where id=?";
            ps=cn.prepareStatement(query);
            ps.setString(5, id);
            ps.setString(1, nom);
            ps.setString(2, ap);
            ps.setString(3, dir);
            ps.setString(4, fecha);
            ps.executeUpdate();
            System.out.println("Registro actualizado");
            JOptionPane.showMessageDialog(null, "Registro Actualizado");

        }catch(Exception e) {
            System.out.println("Error de actualizacion");
            e.printStackTrace();
        }
        return;
    }

    @Override
    public void deleteAlumno(Alumno alumno) {
        conexion conexion=new conexion();
        Connection con=null;
        PreparedStatement ps=null;
        try {
            con=conexion.obtenerConexion();
            String query="Delete from Alumnos where id=?";
            ps=con.prepareStatement(query);
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro Eliminado");
        }catch(Exception e) {
            System.out.println("Error al eliminar");
            e.printStackTrace();
        }
        return;
    }
}
