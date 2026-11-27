package visual;

import java.awt.Color;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JTextField;

import dao.daoComuna;
import modelo.Comuna;
import modelo.SistemaCenso;

import javax.swing.JSpinner;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JComboBox;
import modelo.SituacionLaboral;

public class JPActualizarComunas extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txSede;
	private daoComuna d = new daoComuna();

	/**
	 * Create the panel.
	 */
	public JPActualizarComunas(JFrame marco, SistemaCenso s, int numComunaViejo) {
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 704, 533);
		setLayout(null);
		
		JLabel lblActualizarComuna = new JLabel("Actualizar Comuna");
		lblActualizarComuna.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblActualizarComuna.setBounds(29, 46, 234, 32);
		add(lblActualizarComuna);
		
		JLabel lblNmeroDeComuna_2 = new JLabel("Número de comuna nuevo:");
		lblNmeroDeComuna_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNmeroDeComuna_2.setBounds(29, 125, 202, 24);
		add(lblNmeroDeComuna_2);
		
		JLabel lblNmeroDeComuna_2_1 = new JLabel("Nombre de sede nuevo:");
		lblNmeroDeComuna_2_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNmeroDeComuna_2_1.setBounds(28, 183, 175, 24);
		add(lblNmeroDeComuna_2_1);
		
		JSpinner numComunaNuev = new JSpinner();
		numComunaNuev.setBounds(251, 129, 70, 20);
		add(numComunaNuev);
		
		txSede = new JTextField();
		txSede.setColumns(10);
		txSede.setBounds(251, 185, 122, 25);
		add(txSede);
		

		
		JButton btnVolver = new JButton("volver");
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVolver.setBounds(10, 475, 133, 32);
		add(btnVolver);
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPVerComunas(marco, s));
			marco.validate();
			
			}
		});

		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				d.actualizarComunaPorParametro( numComunaViejo, txSede.getText(), (int) numComunaNuev.getValue() );
				for (Comuna c : s.getComunas()) {
					if (c.getNumComuna() == numComunaViejo) {
						c.setNumComuna((int) numComunaNuev.getValue());
						c.setSede(txSede.getText());
					}
				}
			}
		});
		btnActualizar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnActualizar.setBounds(91, 254, 170, 39);
		add(btnActualizar);
		

		
		
	}
	

}
