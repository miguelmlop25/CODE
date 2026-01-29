package DAOPARADIGMAS;

public class Producto {
    int id;
    String nom;
    Double pre;
    int stock;

    public Producto() {
    }

    public Producto(int id, String nom, Double pre, int stock) {
        super();
        this.id = id;
        this.nom = nom;
        this.pre = pre;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Double getPre() {
        return pre;
    }

    public void setPre(Double pre) {
        this.pre = pre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}