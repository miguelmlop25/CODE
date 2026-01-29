package TAREAPATRONDAO.conexion;

//Importamos lo necesario para poder hacer la conexion y la interfaz
import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JPanel;
import javax.swing.JTextField;


public class conexion {

    Connection conexion = null;

    //Dattos para conectarnos al SQL
    String usuario = "sa";
    String contrasenia = "1234";
    String db = "Escuela2";
    String puerto = "1433";

    // Definimos estas variables de tipo string
    String id, nom, ap, dir, fecha, nvac;

    //Realizamos la conexion a SQL
    public Connection obtenerConexion() {
        try {
            String cadena = "jdbc:sqlserver://localhost:1433;" + "databaseName=" + db;
            conexion = DriverManager.getConnection(cadena, usuario, contrasenia);
            JOptionPane.showMessageDialog(null, "Conexion exitosa ");

        } catch (Exception e) {
            System.out.printf("Error: " + e.toString());
        }
        return conexion;
    }

    //Metodo Insertar con los campos id, nombre, apellido, direccion, y fecha de nacimiento
    public PreparedStatement Insertar() {
        conexion conexion=new conexion();
        Connection cn=null;
        PreparedStatement pstm=null;

        try {
            cn=conexion.obtenerConexion();
            String insert="insert into Alumnos values (?,?,?,?,?)";
            pstm=cn.prepareStatement(insert);
            pstm.setString(1, id);
            pstm.setString(2, nom);
            pstm.setString(3, ap);
            pstm.setString(4, dir);
            pstm.setString(5, fecha);
            pstm.executeUpdate();
            System.out.println("Registro insertado");
            JOptionPane.showMessageDialog(null, "Registro Agregado");

        }catch(Exception e) {
            System.out.println("Error al insertar");
            e.printStackTrace();


        }return pstm;

    }

    //Metodo seleccionar (Con el id se puede buscar cualquier registro)
    public PreparedStatement Seleccionar() {
        conexion con=new conexion();
        Connection cn=null;
        PreparedStatement pstm=null;
        ResultSet rs=null;
        try {
            cn=con.obtenerConexion();
            String seleccionar="Select * from Alumnos where id=?";
            pstm=cn.prepareStatement(seleccionar);
            pstm.setString(1, id);
            rs=pstm.executeQuery();
            if(rs.next()) {
                id=rs.getString(1);
                nom=rs.getString(2);
                ap=rs.getString(3);
                dir=rs.getString(4);
                fecha=rs.getString(5);
                System.out.println("Consulta Exitosa");
            }else {
                JOptionPane.showMessageDialog(null, "No existe ningun Alumno con ese ID");
            }
        }catch(Exception e) {
            e.printStackTrace();
            System.out.println(" Error al consultar");
        }
        return pstm;

    }

    // Metodo actualizar (mediante el id se pueden modificar los datos necesarios)
    public PreparedStatement Actualizar() {
        conexion conexion=new conexion();
        Connection cn=null;
        PreparedStatement pstm=null;
        try {
            cn=conexion.obtenerConexion();
            String upd="update Alumnos set nombre=?, apellido=?, domicilio=?, fecha_nacimiento=? where id=?";
            pstm=cn.prepareStatement(upd);
            pstm.setString(5, id);
            pstm.setString(1, nom);
            pstm.setString(2, ap);
            pstm.setString(3, dir);
            pstm.setString(4, fecha);
            pstm.executeUpdate();
            System.out.println("Registro actualizado");
            JOptionPane.showMessageDialog(null, "Registro Actualizado");

        }catch(Exception e) {
            System.out.println("Error de actualizacion");
            e.printStackTrace();
        }
        return pstm;
    }

    //Metodo Eliminar (El usuario ingresa el id y se elimina ese registro)
    public PreparedStatement Eliminar() {
        conexion conexion=new conexion();
        Connection cn=null;
        PreparedStatement pstm=null;

        try {
            cn=conexion.obtenerConexion();
            String query="Delete from  Alumnos where id=?";
            pstm=cn.prepareStatement(query);
            pstm.setString(1, id);
            pstm.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro Eliminado");


        }catch(Exception e) {
            System.out.println("Error al borrar registro");
            e.printStackTrace();

        }return pstm;

    }
}
