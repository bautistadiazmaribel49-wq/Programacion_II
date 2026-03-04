package Laboratorio;

import java.util.Scanner;

public class TestEcuacionLineal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // Solicitar datos al usuario según el ejemplo del enunciado
        System.out.print("Ingrese a, b, c, d, e, f: ");
        
        double a = lector.nextDouble();
        double b = lector.nextDouble();
        double c = lector.nextDouble();
        double d = lector.nextDouble();
        double e = lector.nextDouble();
        double f = lector.nextDouble();

        // Crear el objeto pasando los 6 argumentos requeridos
        EcuacionLineal ecuac1 = new EcuacionLineal(a, b, c, d, e, f);

        // Mostrar el resultado o indicar si no tiene solución
        if (ecuac1.tieneSolucion()) {
            System.out.println("x = " + ecuac1.getX() + ", y = " + ecuac1.getY());
        } else {
            System.out.println("La ecuación no tiene solución");
        }

        lector.close(); 
    }
}
