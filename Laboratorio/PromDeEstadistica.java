package Laboratorio;
import java.util.Scanner;

public class PromDeEstadistica {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double[] numeros = new double[10];

        System.out.println("Ingrese 10 numeros:");

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = teclado.nextDouble();
        }

        Estadistica estad = new Estadistica(numeros);

        System.out.printf("El promedio es %.2f%n",
                estad.promedio());

        System.out.printf("La desviacion estandar es %.5f%n",
                estad.desviacion());

        teclado.close();
    }
}