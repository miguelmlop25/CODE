package P03_Clases.TareaNomina;

import java.util.Scanner;

public class PruebaNomina {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        String nombreEmpleadoN;
        int numeroidN;
        double pagoPorHoraN;
        double horasTrabajadasN;
        // Empleado 1
        System.out.println("Dame el nombre del empleado: ");
        nombreEmpleadoN = entrada.next();
        System.out.println("Dame el número de identificción: ");
        numeroidN = entrada.nextInt();
        System.out.println("Dame la tarifa de pago por hora: ");
        pagoPorHoraN = entrada.nextDouble();
        System.out.println("Dame las horas trabajadas: ");
        horasTrabajadasN = entrada.nextDouble();
        Nomina Empleado1=new Nomina(nombreEmpleadoN, numeroidN, pagoPorHoraN, horasTrabajadasN);
        System.out.println("Salario bruto: " + Empleado1.obtenerSalarioBruto());
        System.out.println("Nombre del Empleado\t\tNúmero de identificación\t\tTarifa de pago por hora\t\tHoras trabajadas\t\tSalario bruto");
        System.out.println("-------------------------------------------------------------------------------------------------------------------");
        System.out.println(Empleado1.obtenerDatos());
    }
}
