package HERENCIA.HERENCIAEJEM2;

public class PruebaBarco {
    public static void main(String[] args){
        Barco B1 = new Barco("La Niña", "2006");
        Crucero C1 = new Crucero("La Pinta", "1994",  4500);
        BarcoCarga BC1 = new BarcoCarga("La Santa Maria", "2019", 32000);

        Barco B2 = new Barco("Carabelas", "2001");
        Crucero C2 = new Crucero("Titanic", "2018", 3600);
        BarcoCarga BC2 = new BarcoCarga("Altamar", "2015", 25000);

        System.out.println(B1);
        System.out.println(B2);
        System.out.println("-----------------------------------");
        System.out.println(C1);
        System.out.println(C2);
        System.out.println("-----------------------------------");
        System.out.println(BC1);
        System.out.println(BC2);
        System.out.println("-----------------------------------");
    }
}
