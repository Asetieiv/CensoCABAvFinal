package visual;

import dao.daoComuna;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import modelo.Comuna;
import modelo.SistemaCenso;
import javax.swing.JScrollPane;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class JPVerComunas extends JPanel {
	
	private JTable table = new JTable();
	private daoComuna d = new daoComuna();
	private DefaultTableModel modelo;
	private static final long serialVersionUID = 1L;
	private JTextField txtIngreseElNumero;
	private Object[] columnas = new Object[] {"Número de comuna", "Sede", "cantidadBarrios"};
	
	/**
	 * Create the panel.
	 */
	public JPVerComunas(JFrame marco, SistemaCenso s) {
		
	JLabel lblConfirmar = new JLabel("");
	lblConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 16));
	lblConfirmar.setBounds(187, 459, 200, 14);
	add(lblConfirmar);
		
	setBackground(new Color(192, 185, 215));
	setBounds(100, 100, 704, 533);
	setLayout(null);

	
	JLabel lblBuscar = new JLabel("Buscar");
	lblBuscar.setFont(new Font("Tahoma", Font.PLAIN, 16));
	lblBuscar.setBounds(108, 95, 109, 19);
	add(lblBuscar);
	

	
	JButton btnVolver = new JButton("Volver");
	btnVolver.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
		marco.setContentPane(new ComunasOpciones(marco, s));
		marco.validate();
		}
	});
	
	
	btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 14));
	btnVolver.setBounds(41, 454, 109, 25);
	add(btnVolver);
	
	JButton btnConsultar = new JButton("Consultar ");
	btnConsultar.setFont(new Font("Tahoma", Font.PLAIN, 16));
	btnConsultar.setBounds(499, 326, 149, 39);
	add(btnConsultar);
	
	txtIngreseElNumero = new JTextField();
	txtIngreseElNumero.setText("Ingrese el numero de comuna");
	txtIngreseElNumero.setColumns(10);
	txtIngreseElNumero.setBounds(187, 94, 195, 25);
	add(txtIngreseElNumero);
	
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
	        int numComuna = (int) table.getValueAt(filaSeleccionada, 0);
	         d.eliminarComunaPorParametro(numComuna);
	         lblConfirmar.setText("Eliminado con éxito!");
	        }
	});
	
	
	btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 16));
	btnEliminar.setBounds(499, 165, 149, 39);
	add(btnEliminar);
	
	JButton btnActualizar = new JButton("Actualizar");
	btnActualizar.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
	    int filaSeleccionada = table.getSelectedRow(); // toma la posicion de la fila seleccionada en el jtable
        // consigue el numComuna de la fila seleccionada (como X y Y, X seria la fila y 0 la columna, el 0 nos permite conseguir el numComuna ya q es el primer valror de la columna)
	    int numComunaViejo = (int) table.getValueAt(filaSeleccionada, 0);
		marco.setContentPane(new JPActualizarComunas(marco, s, numComunaViejo));
		marco.validate();
		
		}
	});
	btnActualizar.setFont(new Font("Tahoma", Font.PLAIN, 16));
	btnActualizar.setBounds(499, 243, 149, 39);
	add(btnActualizar);
	
	JLabel lblVerC = new JLabel("Ver comunas");
	lblVerC.setFont(new Font("Tahoma", Font.PLAIN, 26));
	lblVerC.setBounds(37, 28, 234, 32);
	add(lblVerC);
	
	JScrollPane scrollPane = new JScrollPane();
	scrollPane.setBounds(42, 157, 375, 248);
	add(scrollPane);
	
	scrollPane.setViewportView(table);
	llenarTabla();
}
	
	public void vaciarTabla() {
	    modelo.setRowCount(0);
	}	
	
	public void llenarTabla() {
	    modelo = new DefaultTableModel(columnas, 0);
	    table.setModel(modelo);
	    for (Comuna c : d.consultar()) {
	        modelo.addRow(new Object[] {
	            c.getNumComuna(),
	            c.getSede(),
	            c.cantidadDeBarrios(),
	        });
	    }
	    
	    
	}
}
