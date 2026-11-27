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

public class PersonasOpciones extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public PersonasOpciones(JFrame marco, SistemaCenso s) {
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 704, 533);
		setLayout(null);
		
		JLabel lblPersonas = new JLabel("Personas");
		lblPersonas.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblPersonas.setBounds(48, 42, 234, 32);
		add(lblPersonas);
		
		JButton btnVerPersonas = new JButton("Ver personas");
		btnVerPersonas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPVerPersonas(marco, s));
			marco.validate();
			
			}
		});
		btnVerPersonas.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVerPersonas.setBounds(240, 173, 161, 39);
		add(btnVerPersonas);
		JButton btnGuardarPersonas = new JButton("Guardar personas");
		btnGuardarPersonas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPAgregarPersonas(marco, s));
			marco.validate();
			
			}
		});
		btnGuardarPersonas.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnGuardarPersonas.setBounds(240, 246, 161, 39);
		add(btnGuardarPersonas);
		
		JButton btnVolver = new JButton("volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPPrincipal(marco, s));
			marco.validate();
			
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVolver.setBounds(23, 473, 133, 32);
		add(btnVolver);
	}

}
