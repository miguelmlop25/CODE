package DATAACCESOBJECT.DaoImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class conexion {
    Connection conexion = null;

    String usuario = "sa";
    String contrasena = "1234";
    String db = "Escuela2";
    String puerto = "1433";

    public Connection obtenerConexion() {
        try{
            String cadena = "jdbc:sqlserver://MATEBOOKXPRO:"+puerto+";"+"databaseName="+db;
            conexion = DriverManager.getConnection(cadena, usuario, contrasena);
            JOptionPane.showMessageDialog(null, "Conexion exitosa");
        } catch (Exception e) {
            System.out.printf("Error: "+e.toString());
        }
        return conexion;
    }
}