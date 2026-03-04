package Laboratorio;

public class Estadistica {

    private double[] valores;

    // Constructor
    public Estadistica(double[] valores) {
        this.valores = valores;
    }

    // Método promedio
    public double promedio() {
        double total = 0;

        for (double num : valores) {
            total += num;
        }

        return total / valores.length;
    }

    // Método desviación estándar
    public double desviacion() {

        double media = promedio();
        double suma = 0;

        for (double num : valores) {
            suma += Math.pow(num - media, 2);
        }

        return Math.sqrt(suma / (valores.length - 1));
    }
}