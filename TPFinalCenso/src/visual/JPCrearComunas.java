package visual;
import modelo.SistemaCenso;
import dao.daoComuna;
import java.awt.Color;
import modelo.Barrio;
import java.util.ArrayList;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import modelo.Comuna;

import javax.swing.JSpinner;
public class JPCrearComunas extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField tfSede;
	private JSpinner jsNum;

	/**
	 * Create the panel.
	 */
	public JPCrearComunas(JFrame marco, SistemaCenso s) {
		setLayout(null);
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 704, 533);
		setLayout(null);

		JLabel lblsede = new JLabel("Nombre de sede");
		lblsede.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblsede.setBounds(50, 115, 127, 24);
		add(lblsede);

		JLabel lblNum = new JLabel("N�mero");
		lblNum.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNum.setBounds(50, 175, 100, 25);
		add(lblNum);
		


		
		JLabel lblTitulo = new JLabel("Crear comuna");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblTitulo.setBounds(31, 39, 234, 32);
		add(lblTitulo);
		JLabel lblConfirmar = new JLabel("");
		lblConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblConfirmar.setBounds(165, 308, 200, 14);
		add(lblConfirmar);
		
		tfSede = new JTextField();
		tfSede.setColumns(10);
		tfSede.setBounds(187, 117, 122, 25);
		add(tfSede);
		jsNum = new JSpinner();
		JButton btnVolver = new JButton("volver");
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVolver.setBounds(10, 473, 133, 32);
		add(btnVolver);
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new ComunasOpciones(marco, s));
			marco.validate();
			
			}
		});

		JButton btnNewButton = new JButton("Guardar");
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton.setBounds(165, 242, 170, 39);
		add(btnNewButton);
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				lblConfirmar.setText("");
			}
		});
		btnNewButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        daoComuna dao = new daoComuna();
		        Comuna p1 = capturarDatos();
		        s.agregarComunas(p1);
		        dao.agregarComunaxParametro(p1);
				lblConfirmar.setText("Comuna creada con éxito!");
		    }
		});
		
		
		jsNum = new JSpinner();
		jsNum.setBounds(187, 179, 53, 20);
		add(jsNum);
	}
	
	
	
	public Comuna capturarDatos() {
		String sede = tfSede.getText();
		int intNumComuna = (int) jsNum.getValue();
		ArrayList <Barrio> b = new ArrayList<>();

		Comuna c = new Comuna(intNumComuna, sede, b);
		return c;
		}
}
