package co.edu.udistrital.model;

public class Operacion {

	public double sumar(double x, double y) {
		return (x+y);
	}
	
	public double restar(double x, double y) {
		return (x-y);
	}
	
	public double multiplicar(double x, double y) {
		return (x*y);
	}
	
	public double dividir(double x, double y) {
		if(y != 0.0) {
			return (x/y);
		}else {
			return Double.NaN;
		}
	}
}
