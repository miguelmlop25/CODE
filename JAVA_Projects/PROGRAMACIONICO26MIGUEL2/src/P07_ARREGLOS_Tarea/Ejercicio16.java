package P07_ARREGLOS_Tarea;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        float primer[],segundo[],tercer[];
        float sumaPrimer=0,sumaSegundo=0,sumaTercer=0,sumaAlumno=0;
        float promedioPrimer,promedioSegundo,promedioTercero,promedioAlumno;
        int posicion;

        primer = new float[5];  //creamos los arreglos con 5 elementos
        segundo = new float[5];
        tercer = new float[5];

        System.out.println("Digite las notas del primer trimestre: ");
        for (int i=0;i<5;i++) {
            System.out.print("Alumno [" + i + "]: ");
            primer[i] = entrada.nextFloat();

            sumaPrimer += primer[i]; //sumamos todas las notas del primer trimestre
        }

        System.out.println("Digite las notas del segundo trimestre: ");
        for (int i=0;i<5;i++) {
            System.out.print("Alumno [" + i + "]: ");
            segundo[i] = entrada.nextFloat();

            sumaSegundo += segundo[i];
        }

        System.out.println("Digite las notas del tercer trimestre: ");
        for (int i=0;i<5;i++) {
            System.out.print("Alumno [" + i + "]: ");
            tercer[i] = entrada.nextFloat();

            sumaTercer += tercer[i];
        }

        //Sacamos los promedios de cada uno de los trimestres
        promedioPrimer = sumaPrimer/5;
        promedioSegundo = sumaSegundo/5;
        promedioTercero = sumaTercer/5;

        //Ahora pedir la posicion del alumno N para sacar su promedio
        do{
            System.out.print("\nDigite la posicion del alumno (0-4), para sacar el promedio: ");
            posicion = entrada.nextInt();
        }while (posicion<0 || posicion>4);

        //Sacamos la suma de las notas del alumno
        sumaAlumno = primer[posicion] + segundo[posicion]+ tercer[posicion];
        promedioAlumno = sumaAlumno/3;

        System.out.println("\nMostrando los datos requeridos");
        System.out.println("\nPromedio Primer trimestre: "+ promedioPrimer);
        System.out.println("\nPromedio Segundo trimestre: "+ promedioSegundo);
        System.out.println("\nPromedio Tercer trimestre: "+ promedioTercero);
        System.out.println("\nPromedio del alumno: "+ promedioAlumno);
    }
}