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

public class ComunasOpciones extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public ComunasOpciones(JFrame marco, SistemaCenso s) {
		
		
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 792, 565);
		setLayout(null);
		
		JLabel lblComunas = new JLabel("Comunas");
		lblComunas.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblComunas.setBounds(41, 39, 234, 32);
		add(lblComunas);
		
		JButton btnVer = new JButton("Ver comunas");
		btnVer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPVerComunas(marco, s));
			marco.validate();
			
			}
		});
		btnVer.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVer.setBounds(280, 185, 161, 39);
		add(btnVer);
		
		JButton btnCrear = new JButton("Guardar comunas");
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPCrearComunas(marco, s));
			marco.validate();
			
			}
		});
		btnCrear.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnCrear.setBounds(280, 263, 161, 39);
		add(btnCrear);
		
		JButton btnVolver = new JButton("volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPPrincipal(marco, s));
			marco.validate();
			
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVolver.setBounds(21, 471, 133, 32);
		add(btnVolver);
	}
}
