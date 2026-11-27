package visual;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import modelo.SistemaCenso;

public class JPPrincipal extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public JPPrincipal(JFrame marco, SistemaCenso s) {
		setLayout(null);
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 792, 565);
		setLayout(null);
		
		JLabel lblTitulo = new JLabel("Sistema de Censo CABA");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 28));
		lblTitulo.setBounds(24, 22, 323, 69);
		add(lblTitulo);
		
		JLabel lblSubtitulo = new JLabel("TP final");
		lblSubtitulo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblSubtitulo.setBounds(24, 74, 188, 17);
		add(lblSubtitulo);
		
		JButton btnComuna = new JButton("Comunas");
		btnComuna.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new ComunasOpciones(marco, s));
				marco.validate();
			}
		});
		btnComuna.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnComuna.setBounds(295, 156, 161, 39);
		add(btnComuna);
		
		JButton btnBarrio = new JButton("Barrios");
		btnBarrio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new BarriosOpciones(marco, s));
				marco.validate();
			}
		});
		btnBarrio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnBarrio.setBounds(295, 232, 161, 39);
		add(btnBarrio);
		
		JButton btnPersonas = new JButton("Personas");
		btnPersonas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new PersonasOpciones(marco, s));
				marco.validate();
			}
		});
		btnPersonas.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnPersonas.setBounds(295, 310, 161, 39);
		add(btnPersonas);

		

	}
}


