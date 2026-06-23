package co.edu.udistrital.view;

import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class VistaVentanasEmergentes {
	
	public VistaVentanasEmergentes() {
		
	}

	public void mostrarInformacion(String mensaje) {
		JOptionPane.showMessageDialog(null,mensaje);
	}
	
	public int mostrarBotones(ActionListener controlador) {
		final int[] opcion = new int[]{5};
		
		JFrame menu = new JFrame("Menú de opciones");
		menu.setSize(350 , 350);
		menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		menu.setLocationRelativeTo(null);
		
		JPanel panel = new JPanel(new GridLayout ( 5, 1, 10, 10));
		JButton btnSumar = new JButton ("Sumar Números");
		JButton btnRestar = new JButton ("Restar Números");
		JButton btnMultiplicar = new JButton ("Multiplicar Números");
		JButton btnDivision = new JButton ("División Números");
		JButton btnSalir = new JButton ("Salir"); 
		
		btnSumar.setActionCommand("SUMAR");
		btnRestar.setActionCommand("RESTAR");
		btnMultiplicar.setActionCommand("MULTIPLICAR");
		btnDivision.setActionCommand("DIVIDIR");
		btnSalir.setActionCommand("SALIR");
		
		btnSumar.addActionListener(controlador);
		btnRestar.addActionListener(controlador);
		btnMultiplicar.addActionListener(controlador);
		btnDivision.addActionListener(controlador);
		btnSalir.addActionListener(controlador);
		
		panel.add(btnSumar);
		panel.add(btnRestar);
		panel.add(btnMultiplicar);
		panel.add(btnDivision);
		panel.add(btnSalir);
		
		menu.add(panel);
		
		menu.setVisible(true);
		return opcion[0];
	}
	
	public String leerDato(String mensaje) {
		String dato = JOptionPane.showInputDialog(mensaje);
		return dato;
	}
}
