package P03_Clases.FabricaDeWidgets;

public class PruebaFabrica {
    public static void main(String[] args){
        System.out.println("El número de días que tomará producir 640 widgets es: ");
        Fabrica factoryA= new Fabrica(640);
        System.out.println(factoryA.getWidgetsnumbers());
    }
}
