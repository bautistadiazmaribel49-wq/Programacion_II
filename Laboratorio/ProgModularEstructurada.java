package Laboratorio;

import java.util.Scanner;

public class ProgModularEstructurada {

    public static double promedio(double[] valores) {

        double suma = 0;

        for (double n : valores) {
            suma += n;
        }

        return suma / valores.length;
    }

    public static double desviacion(double[] valores) {

        double media = promedio(valores);
        double suma = 0;

        for (double n : valores) {
            suma += Math.pow(n - media, 2);
        }

        return Math.sqrt(suma / (valores.length - 1));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double[] datos = new double[10];

        System.out.println("Ingrese 10 numeros:");

        for (int i = 0; i < datos.length; i++) {
            datos[i] = sc.nextDouble();
        }

        System.out.printf("El promedio es %.2f%n",
                promedio(datos));

        System.out.printf("La desviacion estandar es %.5f%n",
                desviacion(datos));

        sc.close();
    }
}