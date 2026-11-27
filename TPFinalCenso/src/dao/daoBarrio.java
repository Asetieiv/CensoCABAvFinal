package dao;

import dao.Conectar;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Barrio;
import modelo.BarrioComplHab;
import modelo.BarrioTrazForm;
import modelo.BarrioUrbPlanif;
import modelo.Comuna;
import modelo.Persona;
import modelo.Barrio;
public class daoBarrio {
	
	private Conectar conectar = new Conectar();
	
	
	public void actualizarBarrioPorParametro(String nombre, float superficie, int cantEdificios, float asfaltoEnCalles, int numLey, Boolean tieneConformidad, int cantMonoblocks, Boolean tieneConsorcio, String tipoDeBarrio, int numComuna, String nombreViejo	) {
	    String sql = "UPDATE barrio SET superficie = ?, cantEdificios = ?, asfaltoEnCalles = ?, numLey = ?, tieneConformidad = ?, cantMonoblocks = ?, tieneConsorcio = ?, tipoDeBarrio = ?, comuna_numComuna = ?, nombre = ? WHERE nombre = ?";
	    try (Connection conexion = DriverManager.getConnection(conectar.getPath(), conectar.getUser(), conectar.getPsw())) {
	        PreparedStatement stmt = conexion.prepareStatement(sql);
	        stmt.setFloat(1, superficie);
	        stmt.setObject(2, cantEdificios);
	        stmt.setObject(3, asfaltoEnCalles);
	        stmt.setObject(4, numLey);
	        stmt.setObject(5, tieneConformidad);
	        stmt.setObject(6, cantMonoblocks);
	        stmt.setObject(7, tieneConsorcio);
	        stmt.setString(8, tipoDeBarrio);
	        stmt.setObject(9, numComuna);
	        stmt.setString(10, nombre);
	        stmt.setString(11, nombreViejo);
	        stmt.executeUpdate();
	        System.out.println("Se modificó");
	        stmt.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	public void agregarBarrioxParametro(Barrio b) {
	    Connection c = null;
	    String SQL = "INSERT INTO barrio(nombre, superficie, cantEdificios, asfaltoEnCalles, numLey, tieneConformidad, cantMonoblocks, tieneConsorcio, tipoDeBarrio, comuna_numComuna) VALUES (?,?,?,?,?,?,?,?,?,?)";
	    try {
	        c = conectar.conectar();
	        if (c == null) {
	            return;
	        }
	        PreparedStatement stmt = c.prepareStatement(SQL);
	        stmt.setString(1, b.getNombreBarrio());
	        stmt.setFloat(2, b.getSuperficie());
	        if (b instanceof BarrioTrazForm) {
	            BarrioTrazForm bt = (BarrioTrazForm) b;
	            stmt.setInt(3, bt.getCantEdificios());
	            stmt.setFloat(4, bt.getAsfaltoEnCalles());
	            stmt.setNull(5, java.sql.Types.INTEGER);
	            stmt.setNull(6, java.sql.Types.BOOLEAN);
	            stmt.setNull(7, java.sql.Types.INTEGER);
	            stmt.setNull(8, java.sql.Types.BOOLEAN);
	            stmt.setString(9, "TRAZADO FORMAL");
	        } else if (b instanceof BarrioUrbPlanif) {
	            BarrioUrbPlanif bu = (BarrioUrbPlanif) b;
	            stmt.setNull(3, java.sql.Types.INTEGER);
	            stmt.setNull(4, java.sql.Types.DECIMAL);
	            stmt.setInt(5, (int) bu.getNumLey());
	            stmt.setBoolean(6, bu.getTieneConexionFormal());
	            stmt.setNull(7, java.sql.Types.INTEGER);
	            stmt.setNull(8, java.sql.Types.BOOLEAN);
	            stmt.setString(9, "URBANIZACION PLANIFICADA");	
	        } else if (b instanceof BarrioComplHab) {
	            BarrioComplHab bc = (BarrioComplHab) b;
	            stmt.setNull(3, java.sql.Types.INTEGER);
	            stmt.setNull(4, java.sql.Types.DECIMAL);
	            stmt.setNull(5, java.sql.Types.INTEGER);
	            stmt.setNull(6, java.sql.Types.BOOLEAN);
	            stmt.setInt(7, bc.getCantMonoblocks());
	            stmt.setBoolean(8, bc.getTieneConsorcio());
	            stmt.setString(9, "COMPLEJO HABITACIONAL");
	        }
	        stmt.setInt(10, b.getComuna().getNumComuna());
	        stmt.executeUpdate();
	        System.out.println("Se agregó el barrio con éxito");
	        stmt.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (c != null) {
	                c.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}
	
	public ArrayList<Barrio> consultarBarrios() {
		Connection c = null;
		String sql = "SELECT * FROM barrio";
				ArrayList<Barrio> solucion = new ArrayList<>();
		try {
			c = conectar.conectar();
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {

			    String nombre = rs.getString("nombre");
			    float superficie = rs.getFloat("superficie");
			    int numComuna = rs.getInt("comuna_numComuna");
			    String tipoBarrio = rs.getString("tipoDeBarrio");
			    ArrayList<Barrio> barrios = new ArrayList<Barrio>();
			    Comuna comuna = new Comuna( numComuna, null, barrios);
			    ArrayList<Persona> p = new ArrayList<Persona>();
			    Barrio b = null;
			    
			    if (tipoBarrio.equals("TRAZADO FORMAL")) {

			    	int cantEdif = rs.getInt("cantEdificios");
                    float asfaltoEnCalles = rs.getFloat("asfaltoEnCalles");
			    	BarrioTrazForm s = new BarrioTrazForm(nombre, superficie, comuna, p, cantEdif, asfaltoEnCalles);
			    	b = s;
			    }

			    if (tipoBarrio.equals("URBANIZACION PLANIFICADA")) {
			    	float numLey = rs.getFloat("numLey");
			    	boolean tieneConformidad = rs.getBoolean("tieneConformidad");
			    	BarrioUrbPlanif s = new BarrioUrbPlanif(nombre, superficie, comuna, p, numLey, tieneConformidad);
			        b = s;
			    }

			    if (tipoBarrio.equals("COMPLEJO HABITACIONAL")) {
			    	int cantMonoblocks = rs.getInt("cantMonoblocks");
			    	boolean tieneConsorcio = rs.getBoolean("tieneConsorcio");
			    	BarrioComplHab s = new BarrioComplHab (nombre, superficie, comuna, p, cantMonoblocks, tieneConsorcio);
			        b = s;
			    }
			    if (b != null) {
			        solucion.add(b);
			    }
			}
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return solucion;
	}
	
	public void eliminarBarrioPorParametro (String nombreBarrio) {
		Connection c = null;
		String SQL = "DELETE from barrio WHERE nombre = ?";
		try {
			c = conectar.conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
			stmt.setString(1, nombreBarrio);
			stmt.executeUpdate();
			System.out.println("Se eliminó el registro con éxito!");
		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			try {
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}	
}
