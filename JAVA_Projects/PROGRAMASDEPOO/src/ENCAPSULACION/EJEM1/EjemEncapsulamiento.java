package ENCAPSULACION.EJEM1;

public class EjemEncapsulamiento {
    public static void main(String[] args){
        Computadora C1 = new Computadora();
        C1.setMarca("Huawei");
        C1.setAlmacenamiento(512);
        System.out.println("Marca: " + C1.getMarca() + "\nAlmacenamiento: " + C1.getNumAlmacenamiento());
    }
}

class Computadora{
    private String marca;
    private int almacenamiento;

    public String getMarca(){
        return marca;
    }
    public int getNumAlmacenamiento(){
        return almacenamiento;
    }
    public void setMarca(String marca){
        this.marca=marca;
    }
    public void setAlmacenamiento(int almacenamiento){
        this.almacenamiento=almacenamiento;
    }
}