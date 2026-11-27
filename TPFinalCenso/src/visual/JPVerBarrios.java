package visual;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import modelo.Barrio;
import modelo.BarrioComplHab;
import modelo.BarrioTrazForm;
import modelo.BarrioUrbPlanif;
import modelo.Comuna;
import modelo.SistemaCenso;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import dao.daoBarrio;
import dao.daoComuna;

import javax.swing.JTable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;



public class JPVerBarrios extends JPanel {

	private JTable table = new JTable();
	daoBarrio d = new daoBarrio();
	DefaultTableModel modelo;
	private static final long serialVersionUID = 1L;
	private JTextField txtIngreseElNoseque;
	Object[] columnas = new Object[] {"Nombre", "Superficie", "cantEdificios", "asfaltoEnCalles", "numLey", "tieneConformidad", "cantMonoblocks", "tieneConsorcio", "tipoDeBarrio", "comuna_numComuna"};


	/**
	 * Create the panel.
	 */
	public JPVerBarrios(JFrame marco, SistemaCenso s) {
		
		
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 704, 533);
		setLayout(null);
		
		JLabel lblConfirmar = new JLabel("");
		lblConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblConfirmar.setBounds(201, 461, 200, 14);
		add(lblConfirmar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseExited(MouseEvent e) {
				lblConfirmar.setText("");
			}
		});
		btnEliminar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        int filaSeleccionada = table.getSelectedRow(); // toma la posicion de la fila seleccionada en el jtable
	            // consigue el numComuna de la fila seleccionada (como X y Y, X seria la fila y 0 la columna, el 0 nos permite conseguir el numComuna ya q es el primer valror de la columna)
		        String nombre = (String) table.getValueAt(filaSeleccionada, 0);
		         d.eliminarBarrioPorParametro(nombre);
		         lblConfirmar.setText("Eliminado con éxito!");
		        }
		});
		btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnEliminar.setBounds(499, 165, 149, 39);
		add(btnEliminar);

		
		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblBuscar.setBounds(87, 119, 109, 19);
		add(lblBuscar);
		

		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new BarriosOpciones(marco, s));
			marco.validate();
			
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVolver.setBounds(41, 454, 109, 25);
		add(btnVolver);
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnActualizar.setBounds(499, 243, 149, 39);
		add(btnActualizar);
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new JPActualizarBarrios(marco, s));
			marco.validate();
			
			}
		});
		
		JButton btnConsultar = new JButton("Consultar ");
		btnConsultar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnConsultar.setBounds(499, 326, 149, 39);
		add(btnConsultar);
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				llenarTabla();
				
			}
		});
		
		JLabel lblVerPersonas = new JLabel("Ver Barrios");
		lblVerPersonas.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblVerPersonas.setBounds(41, 38, 234, 32);
		add(lblVerPersonas);
		
		txtIngreseElNoseque = new JTextField();
		txtIngreseElNoseque.setText("Ingrese el noseque del barrio");
		txtIngreseElNoseque.setColumns(10);
		txtIngreseElNoseque.setBounds(151, 118, 195, 25);
		add(txtIngreseElNoseque);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(41, 165, 429, 263);

		scrollPane.setViewportView(table); // Agregamos la JTable al JScrollPane

		add(scrollPane);
		

		

	}
	
	public void vaciarTabla() {
	    modelo.setRowCount(0);
	}
	
	
	public void llenarTabla() {

	    modelo = new DefaultTableModel(columnas, 0);

	    table.setModel(modelo);

	    for (Barrio b : d.consultarBarrios()) {

	    	//se le otorga a todo null, luego se le cambia el valor dependiendo del barrio
	        Object cantEdificios = null;
	        Object asfaltoEnCalles = null;
	        Object numLey = null;
	        Object tieneConformidad = null;
	        Object cantMonoblocks = null;
	        Object tieneConsorcio = null;
	        String tipoDeBarrio = "";

	        if (b instanceof BarrioTrazForm) {
	            BarrioTrazForm bt = (BarrioTrazForm) b;
	            cantEdificios = bt.getCantEdificios();
	            asfaltoEnCalles = bt.getAsfaltoEnCalles();
	            tipoDeBarrio = "TRAZADO FORMAL";
	        }

	        if (b instanceof BarrioUrbPlanif) {
	            BarrioUrbPlanif bu = (BarrioUrbPlanif) b;
	            numLey = bu.getNumLey();
	            tieneConformidad = bu.getTieneConexionFormal();
	            tipoDeBarrio = "URBANIZACION PLANIFICADA";
	        }

	        if (b instanceof BarrioComplHab) {
	            BarrioComplHab bc = (BarrioComplHab) b;
	            cantMonoblocks = bc.getCantMonoblocks();
	            tieneConsorcio = bc.getTieneConsorcio();
	            tipoDeBarrio = "COMPLEJO HABITACIONAL";
	        }
	        
	        //se agrega al jtable
	        modelo.addRow(new Object[] {

	            b.getNombreBarrio(),
	            b.getSuperficie(),
	            cantEdificios,
	            asfaltoEnCalles,
	            numLey,
	            tieneConformidad,
	            cantMonoblocks,
	            tieneConsorcio,
	            tipoDeBarrio,
	            b.getComuna().getNumComuna()

	        });

	    }

	}
	}


