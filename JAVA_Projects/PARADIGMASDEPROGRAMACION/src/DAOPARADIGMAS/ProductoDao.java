package DAOPARADIGMAS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class ProductoDao implements CRUD {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
    int r;
    public Producto listarID(int id){
        Producto p = new Producto();
        String sql="select * from Producto where IdProducto=?";
        try {
            con=cn.conectar();
            ps=con.prepareStatement(sql);
            ps.setInt(1, id);
            rs=ps.executeQuery();
            while(rs.next()) {
                p.setId(rs.getInt(1));
                p.setNom(rs.getString(2));
                p.setPre(rs.getDouble(3));
                p.setStock(rs.getInt(4));
            }
        }catch(Exception e){
        }return p;
    }
    @Override
    public List listar() {
        List<Producto>lista = new ArrayList<>();
        String sql="select * from producto";
        try {
            con = cn.conectar();
            ps=con.prepareStatement(sql);
            rs=ps.executeQuery();
            while(rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt(1));
                p.setNom(rs.getString(2));
                p.setPre(rs.getDouble(3));
                p.setStock(rs.getInt(4));
                lista.add(p);
            }
        }catch(Exception e) {
        }
        return lista;
    }
    @Override
    public int add(Object[] o) {
        int r=0;
        String sql="insert into producto(Nombres,Precio,Stock)values(?,?,?)";
        try {
            con = cn.conectar();
            ps=con.prepareStatement(sql);
            ps.setObject(1, o[0]);
            ps.setObject(2, o[1]);
            ps.setObject(3, o[2]);
            ps.executeUpdate();
        }catch(Exception e) {
        }
        return r;
    }
    @Override
    public int actualizar(Object[] o) {
        int r=0;
        //String sql="update producto set Nombres=?,Precio=?,Stock=?;
        try{
            con=cn.conectar();
            //ps=con.prepareStatement(sql);
            ps.setObject(1, o[0]);
            ps.setObject(2, o[1]);
            ps.setObject(3, o[2]);
            ps.setObject(4, o[3]);
            ps.executeUpdate();
        }catch(Exception e) {
        }
        return r;
    }
    @Override
    public void eliminar(int id) {
        String sql="Delete from Producto where IdProducto=?";
        try {
            con=cn.conectar();
            ps=con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        }catch(Exception e){
        }
    }
    public int actualizarStock(int cant, int idp) {
        String sql="update producto set Stock=? where IdProducto=?";
        try {
            con=cn.conectar();
            ps=con.prepareStatement(sql);
            ps.setInt(1, cant);
            ps.setInt(2, idp);
            ps.executeUpdate();
        }catch(Exception e){
        }return r;
    }
}