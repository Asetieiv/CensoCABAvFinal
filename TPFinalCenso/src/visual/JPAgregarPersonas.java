package visual;

import javax.swing.JPanel;
import dao.daoPersona;
import java.time.LocalDate;
import modelo.SistemaCenso;
import modelo.Barrio;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;

import modelo.SituacionLaboral;
import modelo.Comuna;
import modelo.Persona;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingConstants;
public class JPAgregarPersonas extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField tfNombre;
	private JTextField tfDni;
	private JTextField txNacimiento;

	private JComboBox<SituacionLaboral> cbSituacion;
	private JComboBox cbBarrio;
	
	/**
	 * Create the panel.
	 */
	public JPAgregarPersonas(JFrame marco, SistemaCenso s) {
		JLabel lblConfirmar = new JLabel("");
		lblConfirmar.setHorizontalAlignment(SwingConstants.CENTER);
		lblConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblConfirmar.setBounds(150, 454, 221, 24);
		add(lblConfirmar);
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 792, 565);
		setLayout(null);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNombre.setBounds(50, 115, 127, 24);
		add(lblNombre);
		
		JLabel lblDni = new JLabel("DNI");
		lblDni.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblDni.setBounds(50, 175, 215, 25);
		add(lblDni);
		
		JLabel lblFechaNac = new JLabel("Fecha de nacimiento");
		lblFechaNac.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblFechaNac.setBounds(50, 235, 127, 24);
		add(lblFechaNac);
		
		JLabel lblSituacion = new JLabel("Situación laboral");
		lblSituacion.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblSituacion.setBounds(50, 295, 215, 20);
		add(lblSituacion);
		
		JLabel lblBarrio = new JLabel("Barrio");
		lblBarrio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblBarrio.setBounds(50, 349, 82, 21);
		add(lblBarrio);
		
		tfNombre = new JTextField();
		tfNombre.setBounds(180, 117, 159, 25);
		add(tfNombre);
		tfNombre.setColumns(10);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				lblConfirmar.setText("");
			}
		});

		btnGuardar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnGuardar.setBounds(180, 403, 159, 39);
		add(btnGuardar);
		
		JLabel lblTitulo = new JLabel("Agregar personas");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblTitulo.setBounds(31, 39, 234, 32);
		add(lblTitulo);
		
		tfDni = new JTextField();
		tfDni.setColumns(10);
		tfDni.setBounds(180, 177, 159, 25);
		add(tfDni);
		
		txNacimiento = new JTextField();
		txNacimiento.setText("AAAA-MM-DD");
		txNacimiento.setColumns(10);
		txNacimiento.setBounds(180, 237, 159, 25);
		add(txNacimiento);
		
		cbSituacion = new JComboBox<SituacionLaboral>();
		cbSituacion.setBounds(180, 293, 159, 24);
		add(cbSituacion);
		cbSituacion.addItem(SituacionLaboral.DESOCUPADO);
		cbSituacion.addItem(SituacionLaboral.OCUPADO);
		cbSituacion.addItem(SituacionLaboral.SUBOCUPADO);
		
		cbBarrio = new JComboBox<Barrio>();
		cbBarrio.setBounds(180, 346, 159, 24);
		add(cbBarrio);
		
		for (Comuna c : s.getComunas()) {
			for (Barrio b : c.getBarrios()) {
			cbBarrio.addItem(b);
		    }
		}

		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new PersonasOpciones(marco, s));
			marco.validate();
			
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVolver.setBounds(31, 477, 109, 25);
		add(btnVolver);
		

		
		//Crea la Persona con los datos capturados y la guarda en la bd
		btnGuardar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        daoPersona dao = new daoPersona();
		        Persona p1 = capturarDatos();
		        dao.agregarPersonaxParametro(p1);
		        p1.getBarrio().agregarPersonas(p1);
		        lblConfirmar.setText("Persona guardada con éxito!");
		    }
		});
	}
	
	//captura los datos de la persona
	public Persona capturarDatos() {
		String nombreCompleto = tfNombre.getText();
		String dNI = tfDni.getText();
		String fechaNacimiento = txNacimiento.getText();
		SituacionLaboral situacionLab = (SituacionLaboral) cbSituacion.getSelectedItem();
		Barrio b = (Barrio) cbBarrio.getSelectedItem(); 
		Persona p = new Persona (nombreCompleto, dNI, fechaNacimiento, situacionLab, b);
		return p;
		}
	
	}

