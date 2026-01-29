package DAOPARADIGMAS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Conexion {
    Connection con;
    public Connection conectar() {
        try {
            String conexionUrl = "jdbc:sqlserver://DESKTOP-8S6CG5M:1433;" +
                    "database = bd_ventas;" +
                    "integratedSecurity=true;encrypt=true;trustServerCertificate=true";
            con = DriverManager.getConnection(conexionUrl);
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode());
            System.out.println("error de conexión" );
            System.out.println(ex.getMessage());
            System.out.println(ex.getStackTrace());

        }
        return con;
    }
}