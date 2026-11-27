package visual;

import java.awt.Color;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import dao.daoPersona;
import modelo.Comuna;
import modelo.SistemaCenso;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import modelo.Persona;
public class JPVerPersonas extends JPanel {

	
	private static final long serialVersionUID = 1L;
	private JTable table = new JTable();
	DefaultTableModel modelo;
	Object[] columnas = new Object[] {"DNI", "nombreCompleto", "situacionLaboral", "fechaNacimiento", "Barrio_nombre"};
	daoPersona d = new daoPersona();
	private JTextField tfBuscarNombre;
	private JButton btnEliminar;
	private JButton btnActualizar;

	/**
	 * Create the panel.
	 */
	public JPVerPersonas(JFrame marco, SistemaCenso s) {
		setBackground(new Color(192, 185, 215));
		setBounds(100, 100, 704, 533);
		setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(41, 154, 395, 275);
		add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		tfBuscarNombre = new JTextField();
		tfBuscarNombre.setText("Ingrese el DNI");
		tfBuscarNombre.setColumns(10);
		tfBuscarNombre.setBounds(177, 118, 159, 25);
		add(tfBuscarNombre);
		
		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblBuscar.setBounds(87, 119, 109, 19);
		add(lblBuscar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        int filaSeleccionada = table.getSelectedRow()+1; // toma la posicion de la fila seleccionada en el jtable
		        String dni = table.getValueAt(filaSeleccionada, 0).toString();
				d.eliminarPersonaPorParametro(dni);
			}
		});
		btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnEliminar.setBounds(499, 190, 149, 39);
		add(btnEliminar);
		
		btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnActualizar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnActualizar.setBounds(499, 259, 149, 39);
		add(btnActualizar);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			marco.setContentPane(new PersonasOpciones(marco, s));
			marco.validate();
			
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnVolver.setBounds(41, 454, 109, 25);
		add(btnVolver);
		
		JButton btnConsultar = new JButton("Consultar ");
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				llenarTabla();
			}
		});
		btnConsultar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnConsultar.setBounds(499, 326, 149, 39);
		add(btnConsultar);
		
		JLabel lblVerPersonas = new JLabel("Ver personas");
		lblVerPersonas.setFont(new Font("Tahoma", Font.PLAIN, 26));
		lblVerPersonas.setBounds(41, 38, 234, 32);
		add(lblVerPersonas);
	}
	
	public void vaciarTabla() {
	    modelo.setRowCount(0);
	}	
	
	public void llenarTabla() {
	    modelo = new DefaultTableModel(columnas, 0);
	    table.setModel(modelo);
	    for (Persona p : d.consultar()) {
	        modelo.addRow(new Object[] {
	            p.getDNI(),
	            p.getnombreCompleto(),	
	            p.getsituacionLab(),
	            p.getFechaDeNacimiento(),
	            p.getBarrio().getNombreBarrio()
	        });
	    }
	}
}
