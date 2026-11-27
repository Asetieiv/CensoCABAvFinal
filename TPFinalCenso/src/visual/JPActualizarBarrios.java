package visual;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

import dao.daoBarrio;
import modelo.Barrio;
import modelo.BarrioComplHab;
import modelo.BarrioTrazForm;
import modelo.BarrioUrbPlanif;
import modelo.Comuna;
import modelo.Persona;
import modelo.SistemaCenso;

public class JPActualizarBarrios extends JPanel {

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
	private JComboBox cbBarrioAct;
	daoBarrio d = new daoBarrio();
	
	/**
	 * Create the panel.
	 */
	public JPActualizarBarrios(JFrame marco, SistemaCenso s) {
		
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
		

		
		JButton btnGuardar = new JButton("Actualizar");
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
		        d.actualizarBarrioPorParametro(tfNombre.getText(), (float) JSsuperficie.getValue(), (int) JSCantEdif.getValue(), (float) JSAsfalto.getValue(), (int) JSNLey.getValue(), chkConformidad.isSelected(), (int) JSMonoblocks.getValue(), ckbConsorcio.isSelected(), (String) cbTipoDeBarrio.getSelectedItem(), (int) cbComunas.getSelectedItem(), (String) cbBarrioAct.getSelectedItem());
		        //se guarda el nombre del barrio que vamos a modificar para despues cambiar su nombre
		        String nombreActual = (String) cbBarrioAct.getSelectedItem();
		        for (Comuna c : s.getComunas()) {
		            for (int i = 0; i < c.getBarrios().size(); i++) {
		                Barrio b = c.getBarrios().get(i);
		                if (b.getNombreBarrio().equals(nombreActual)) {
		                	//Se crea un barrio con valores null, para luego, dependiendo del tipo de barrio, se le asigne los valores de un tipo de barrio
		                    Barrio nuevo = null;
		                    //dependiendo del tipo de barrio que se seleccionó, se crea un nuevo objeto del nuevo tipo
		                    if (cbTipoDeBarrio.getSelectedItem().equals("TRAZADO FORMAL")) {
		                        nuevo = new BarrioTrazForm(tfNombre.getText(), (float) JSsuperficie.getValue(),c, b.getPersonas(), (int) JSCantEdif.getValue(), (float) JSAsfalto.getValue());
		                    } else if (cbTipoDeBarrio.getSelectedItem().equals("URBANIZACION PLANIFICADA")) {
		                        nuevo = new BarrioUrbPlanif(tfNombre.getText(), (float) JSsuperficie.getValue(), c, b.getPersonas(), (float) JSNLey.getValue(), chkConformidad.isSelected());
		                    } else if (cbTipoDeBarrio.getSelectedItem().equals("COMPLEJO HABITACIONAL")) {
		                        nuevo = new BarrioComplHab(tfNombre.getText(), (float) JSsuperficie.getValue(), c, b.getPersonas(), (int) JSMonoblocks.getValue(), ckbConsorcio.isSelected());
		                    }
		                }
		            }
		        }
		    }
		});
		
		JLabel lblTitulo = new JLabel("Actualizar barrio");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblTitulo.setBounds(31, 21, 234, 32);
		add(lblTitulo);
		
		tfNombre = new JTextField();
		tfNombre.setColumns(10);
		tfNombre.setBounds(144, 104, 159, 25);
		add(tfNombre);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPVerBarrios(marco, s));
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
			cbComunas.addItem(c.getNumComuna());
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
		
		JLabel lblLey = new JLabel("N�mero de ley");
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
		
		JLabel lblActualizar = new JLabel("Barrio a actualizar:");
		lblActualizar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblActualizar.setBounds(388, 124, 159, 24);
		add(lblActualizar);

		cbBarrioAct = new JComboBox();
		cbBarrioAct.setBounds(540, 127, 159, 22);
		add(cbBarrioAct);
		
		for (Comuna c : s.getComunas()) {
			for (Barrio b : c.getBarrios()) {
				cbBarrioAct.addItem(b.getNombreBarrio());
		    }
		}
		

		

	}
}
