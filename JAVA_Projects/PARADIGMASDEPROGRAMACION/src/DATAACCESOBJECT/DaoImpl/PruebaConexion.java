package DATAACCESOBJECT.DaoImpl;

import SQL.conexion;

public class PruebaConexion {
    public static void main(String[] args) {
        SQL.conexion con = new conexion();
        con.obtenerConexion();
    }
}