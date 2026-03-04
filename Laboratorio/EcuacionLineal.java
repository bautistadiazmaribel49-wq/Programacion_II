package Laboratorio;

public class EcuacionLineal {
	 private double a;
	    private double b;
	    private double c;
	    private double d;
	    private double e;
	    private double f;

	    // b) Constructor para los argumentos
	    public EcuacionLineal(double a, double b, double c, double d, double e, double f) {
	        this.a = a;
	        this.b = b;
	        this.c = c;
	        this.d = d;
	        this.e = e;
	        this.f = f;
	    }

	    // c) Método tieneSolucion()
	    public boolean tieneSolucion() {
	        return (a * d - b * c) != 0;
	    }

	    // d) Métodos getX() y getY()
	    public double getX() {
	        double denominador = (a * d - b * c);
	        return (e * d - b * f) / denominador;
	    }

	    public double getY() {
	        double denominador = (a * d - b * c);
	        return (a * f - e * c) / denominador;
	    }

}
