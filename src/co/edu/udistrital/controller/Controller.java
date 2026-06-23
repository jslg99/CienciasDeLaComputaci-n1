package co.edu.udistrital.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import co.edu.udistrital.model.Operacion;
import co.edu.udistrital.view.VistaVentanasEmergentes;

public class Controller implements ActionListener {

	private Operacion operacion;
	private VistaVentanasEmergentes vista;
	
	public Controller() {
		operacion = new Operacion();
		vista = new VistaVentanasEmergentes();
	}
	
	public void run() {
		vista.mostrarBotones(this);
	}
	
	public void actionPerformed(ActionEvent e) {
		String comando = e.getActionCommand();
		
		double x = 0.0;
		double y = 0.0;
		
		switch (comando) {
		case "SUMAR":
			x = capturarDato();
			y = capturarDato();
			vista.mostrarInformacion(x + " + " + y + " = " + operacion.sumar(x, y));
			break;
		case "RESTAR":
			x = capturarDato();
			y = capturarDato();
			vista.mostrarInformacion(x + " - " + y + " = " + operacion.restar(x, y));
			break;
		case "MULTIPLICAR":
			x = capturarDato();
			y = capturarDato();
			vista.mostrarInformacion(x + " * " + y + " = " + operacion.multiplicar(x, y));
			break;
		case "DIVIDIR":
			x = capturarDato();
			y = capturarDato();
			Double z = operacion.dividir(x, y);
			if(!Double.isNaN(z)) {
				vista.mostrarInformacion(x + " / " + y + " = " + z);
			} else {
				vista.mostrarInformacion("La operación no es posible!!!");
			}
			break;
		case "SALIR":
			vista.mostrarInformacion(".: Hasta Pronto :.");
			System.exit(0);
			break;
		default:
			vista.mostrarInformacion("Error: Opción no reconocida.");
			break;
		}
	}
	
	public double capturarDato() {
		String aux = vista.leerDato("Ingrese numero real: ");
		return Double.parseDouble(aux);
	}
}
