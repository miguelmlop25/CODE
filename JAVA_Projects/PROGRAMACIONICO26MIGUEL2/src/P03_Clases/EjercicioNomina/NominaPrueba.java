package P03_Clases.EjercicioNomina;

public class NominaPrueba {
    public static void main(String[] args) {
        // trabajador 1
        Nomina trabajadorNomina1= new Nomina();
        trabajadorNomina1.establecerHorasTrabajadas(30);
        trabajadorNomina1.establecerPagoPorHora(200);
        System.out.println("Primer trabajador:");
        System.out.println("Horas trabajadas: "+ trabajadorNomina1.obtenerHorasTrabajadas());
        System.out.println("Pago por hora: "+ trabajadorNomina1.obtenerPagoPorHora());
        System.out.println("Salario bruto: "+ trabajadorNomina1.obtenerSalarioBruto());
        System.out.println("--------------------------------------------------");
        // Trabajador 2

        Nomina trabajadorNomina2= new Nomina();
        trabajadorNomina2.establecerHorasTrabajadas(45);
        trabajadorNomina2.establecerPagoPorHora(200);
        System.out.println("Segundo trabajador:");
        System.out.println("Horas trabajadas: "+ trabajadorNomina2.obtenerHorasTrabajadas());
        System.out.println("Pago por hora: "+ trabajadorNomina2.obtenerPagoPorHora());
        System.out.println("Salario bruto: "+ trabajadorNomina2.obtenerSalarioBruto());
    }
}
