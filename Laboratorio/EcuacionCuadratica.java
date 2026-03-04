package Laboratorio;

public class EcuacionCuadratica {

    private double a;
    private double b;
    private double c;

    // Constructor
    public EcuacionCuadratica(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Discriminante
    public double getDiscriminante() {
        return b * b - 4 * a * c;
    }

    // Primera raíz
    public double getRaiz1() {
        if (getDiscriminante() < 0) {
            return 0;
        }
        return (-b + Math.sqrt(getDiscriminante())) / (2 * a);
    }

    // Segunda raíz
    public double getRaiz2() {
        if (getDiscriminante() < 0) {
            return 0;
        }
        return (-b - Math.sqrt(getDiscriminante())) / (2 * a);
    }
}
