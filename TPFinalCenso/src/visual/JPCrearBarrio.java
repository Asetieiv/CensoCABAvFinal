package visual;
import modelo.SistemaCenso;
import dao.daoBarrio;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import modelo.Barrio;
import modelo.BarrioComplHab;
import modelo.BarrioTrazForm;
import modelo.BarrioUrbPlanif;
import modelo.Comuna;
import modelo.Persona;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JSpinner;
import javax.swing.JCheckBox;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class JPCrearBarrio extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField tfNombre;
	private JComboBox cbTipoDeBarrio;
	private JComboBox cbComunas;
	private JSpinner JSMonoblocks;
	private JCheckBox ckbConsorcio;
	private JSpinner JSCantEdif;
	private JSpinner JSAsfalto;
	private JCheckBox chkConformidad;
	private JSpinner JSNLey;
	private JSpinner JSsuperficie;
	
	/**
	 * Create the panel.
	 */
	public JPCrearBarrio(JFrame marco, SistemaCenso s) {
		
		JLabel lblConfirmar = new JLabel("");
		lblConfirmar.setHorizontalAlignment(SwingConstants.CENTER);
		lblConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblConfirmar.setBounds(233, 441, 246, 24);
		add(lblConfirmar);

		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 792, 565);
		setLayout(null);
		
		JLabel lblsede = new JLabel("Nombre");
		lblsede.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblsede.setBounds(25, 102, 127, 24);
		add(lblsede);
		
		JLabel lblnumero = new JLabel("Superficie");
		lblnumero.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblnumero.setBounds(25, 139, 215, 25);
		add(lblnumero);
		
		JLabel lblCantBarrios = new JLabel("Comuna");
		lblCantBarrios.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblCantBarrios.setBounds(25, 175, 127, 24);
		add(lblCantBarrios);
		

		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				lblConfirmar.setText("");
			}
		});
		btnGuardar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnGuardar.setBounds(270, 383, 170, 39);
		add(btnGuardar);
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Barrio b1 = capturarDatos();
				daoBarrio d = new daoBarrio();
				d.agregarBarrioxParametro(b1);
				b1.getComuna().agregarBarrios(b1);
				lblConfirmar.setText("Barrio creado con éxito!");
			}
		});
		
		JLabel lblTitulo = new JLabel("Crear barrio");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblTitulo.setBounds(31, 39, 234, 32);
		add(lblTitulo);
		
		tfNombre = new JTextField();
		tfNombre.setColumns(10);
		tfNombre.setBounds(144, 104, 159, 25);
		add(tfNombre);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new BarriosOpciones(marco, s));
			marco.validate();
			
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVolver.setBounds(25, 504, 109, 25);
		add(btnVolver);
		
		cbComunas = new JComboBox();
		cbComunas.setBounds(144, 178, 159, 22);
		add(cbComunas);
		for (Comuna c : s.getComunas()) {
			cbComunas.addItem(c);
		}
		
		JLabel lblTipoDeBarrio = new JLabel("Tipo de barrio");
		lblTipoDeBarrio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblTipoDeBarrio.setBounds(25, 210, 109, 24);
		add(lblTipoDeBarrio);


		
		JLabel lblcantEdif = new JLabel("Cantidad de edificios");
		lblcantEdif.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblcantEdif.setBounds(25, 265, 153, 24);
		add(lblcantEdif);
		
		JLabel lblAsfalto = new JLabel("Asfalto en calles");
		lblAsfalto.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblAsfalto.setBounds(25, 300, 153, 24);
		add(lblAsfalto);
		
		JSCantEdif = new JSpinner();
		JSCantEdif.setModel(new SpinnerNumberModel(Integer.valueOf(0), null, null, Integer.valueOf(1)));
		JSCantEdif.setBounds(177, 269, 52, 20);
		add(JSCantEdif);
		
		JSAsfalto = new JSpinner();
		JSAsfalto.setModel(new SpinnerNumberModel(Float.valueOf(0), null, null, Float.valueOf(1)));
		JSAsfalto.setBounds(177, 304, 52, 20);
		add(JSAsfalto);
		
		JLabel lblLey = new JLabel("Número de ley");
		lblLey.setEnabled(false);
		lblLey.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblLey.setBounds(270, 265, 120, 24);
		add(lblLey);
		
		JLabel lblmonoblocks = new JLabel("Cantidad de monoblocks");
		lblmonoblocks.setEnabled(false);
		lblmonoblocks.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblmonoblocks.setBounds(458, 265, 192, 24);
		add(lblmonoblocks);
		
		JSNLey = new JSpinner();
		JSNLey.setEnabled(false);
		JSNLey.setBounds(388, 269, 52, 20);
		add(JSNLey);
		
		JSMonoblocks = new JSpinner();
		JSMonoblocks.setEnabled(false);
		JSMonoblocks.setBounds(652, 269, 52, 20);
		add(JSMonoblocks);
		
		chkConformidad = new JCheckBox("Tiene conformidad");
		chkConformidad.setEnabled(false);
		chkConformidad.setFont(new Font("Tahoma", Font.PLAIN, 16));
		chkConformidad.setBackground(new Color(192, 185, 215));
		chkConformidad.setBounds(266, 301, 200, 23);
		add(chkConformidad);
		
		ckbConsorcio = new JCheckBox("Tiene consorcio");
		ckbConsorcio.setEnabled(false);
		ckbConsorcio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		ckbConsorcio.setBackground(new Color(192, 185, 215));
		ckbConsorcio.setBounds(468, 301, 200, 23);
		add(ckbConsorcio);
		
		
		cbTipoDeBarrio = new JComboBox();
		cbTipoDeBarrio.setBounds(144, 213, 159, 22);
		add(cbTipoDeBarrio);
		cbTipoDeBarrio.addItem("TRAZADO FORMAL");
		cbTipoDeBarrio.addItem("URBANIZANIZACION PLANIFICADA");
		cbTipoDeBarrio.addItem("COMPLEJO HABITACIONAL");
		
		//Un listener que, dependiendo el tipo de barrio seleccionado, se establezcan como false el resto de opciones
		cbTipoDeBarrio.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String tipo = cbTipoDeBarrio.getSelectedItem().toString();
		        if (tipo.equals("COMPLEJO HABITACIONAL")) {
		        	lblmonoblocks.setEnabled(true);
		            JSMonoblocks.setEnabled(true);
		            ckbConsorcio.setEnabled(true);
		            lblAsfalto.setEnabled(false);
		            JSCantEdif.setEnabled(false);
		            JSAsfalto.setEnabled(false);
		            lblLey.setEnabled(false);
		            JSNLey.setEnabled(false);
		            chkConformidad.setEnabled(false);
		            lblcantEdif.setEnabled(false);
		            
		        } else if (tipo.equals("TRAZADO FORMAL")) {
		        	lblmonoblocks.setEnabled(false);
		        	JSMonoblocks.setEnabled(false);
		            ckbConsorcio.setEnabled(false);
		            lblAsfalto.setEnabled(true);
		            JSCantEdif.setEnabled(true);
		            lblcantEdif.setEnabled(true);
		            JSAsfalto.setEnabled(true);
		            lblLey.setEnabled(false);
		            JSNLey.setEnabled(false);
		            chkConformidad.setEnabled(false);

		        } else if (tipo.equals("URBANIZANIZACION PLANIFICADA")) {
		        	lblmonoblocks.setEnabled(false);
		            JSMonoblocks.setEnabled(false);
		            ckbConsorcio.setEnabled(false);
		            lblAsfalto.setEnabled(false);
		            lblcantEdif.setEnabled(false);
		            JSCantEdif.setEnabled(false);
		            JSAsfalto.setEnabled(false);
		            lblLey.setEnabled(true);
		            JSNLey.setEnabled(true);
		            chkConformidad.setEnabled(true);
		        }

		    }
		});
		
		JSsuperficie = new JSpinner();
		JSsuperficie.setModel(new SpinnerNumberModel(Float.valueOf(0), null, null, Float.valueOf(1)));
		JSsuperficie.setBounds(144, 143, 159, 20);
		add(JSsuperficie);
		

		

	}
	
	public Barrio capturarDatos() {
		String nombreBarrio = tfNombre.getText();
		float sup = Float.parseFloat(JSsuperficie.getValue().toString());
		ArrayList <Persona> persona = new ArrayList<>();
		Comuna comuna = (Comuna) cbComunas.getSelectedItem();
		ArrayList <Persona> p = new ArrayList<>();
		Barrio b = null;
		if (cbTipoDeBarrio.getSelectedItem().equals("COMPLEJO HABITACIONAL")) {
			int cantMonoblocks = (int) JSMonoblocks.getValue();
			boolean tieneConsorcio =  ckbConsorcio.isSelected();
            b = new BarrioComplHab (nombreBarrio,sup, comuna, p, cantMonoblocks, tieneConsorcio);
		} else if (cbTipoDeBarrio.getSelectedItem().equals("TRAZADO FORMAL")) {
			int cantEdif = (int) JSCantEdif.getValue();
		    float asfaltoEnCalles = Float.parseFloat(JSAsfalto.getValue().toString());
			b = new BarrioTrazForm (nombreBarrio,sup, comuna, p, cantEdif, asfaltoEnCalles);

		} else if (cbTipoDeBarrio.getSelectedItem().equals("URBANIZANIZACION PLANIFICADA")) {
			int numLey = (int) JSNLey.getValue();
			boolean tieneConformidad = (boolean) chkConformidad.isSelected();
			b = new BarrioUrbPlanif (nombreBarrio,sup, comuna, p, numLey, tieneConformidad);
		}
		return b;
	}
}
