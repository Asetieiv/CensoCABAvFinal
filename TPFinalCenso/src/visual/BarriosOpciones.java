package visual;

import java.awt.Color;

import javax.swing.JPanel;

import modelo.SistemaCenso;

import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class BarriosOpciones extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public BarriosOpciones(JFrame marco, SistemaCenso s) {
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 792, 565);
		setLayout(null);
		
		JLabel lblTitulo = new JLabel("Barrios");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblTitulo.setBounds(49, 44, 234, 32);
		add(lblTitulo);
		
		JButton btnVerBarrios = new JButton("Ver barrios");
		btnVerBarrios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPVerBarrios(marco, s));
			marco.validate();
			
			}
		});
		btnVerBarrios.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVerBarrios.setBounds(296, 185, 161, 39);
		add(btnVerBarrios);
		
		JButton btnGuardarBarrios = new JButton("Guardar barrios");
		btnGuardarBarrios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPCrearBarrio(marco, s));
			marco.validate();
			
			}
		});
		btnGuardarBarrios.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnGuardarBarrios.setBounds(296, 273, 161, 39);
		add(btnGuardarBarrios);
		
		JButton btnVolver = new JButton("volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPPrincipal(marco, s));
			marco.validate();
			
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVolver.setBounds(23, 476, 133, 32);
		add(btnVolver);
	}

}
