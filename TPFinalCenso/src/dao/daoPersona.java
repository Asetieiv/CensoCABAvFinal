package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import modelo.SituacionLaboral;

import modelo.Barrio;
import modelo.Persona;
public class daoPersona {
	
	private Conectar conectar = new Conectar();
	
	
	public ArrayList<Persona> consultar() {
	    Connection c = null;
	    String sql = "SELECT * from personas";
	    ArrayList<Persona> solucion = new ArrayList<>();
	    try {
	        c = conectar.conectar();
	        Statement stmt = c.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	            String dni = rs.getString("DNI");
	            String nombreCompleto = rs.getString("nombreCompleto");
	            SituacionLaboral situacionLaboral = null;
	            if (rs.getString("situacionLaboral").equals("OCUPADO")){
	            	situacionLaboral = SituacionLaboral.OCUPADO;
	            }
	            else if (rs.getString("situacionLaboral").equals("DESOCUPADO")) {
	            	situacionLaboral = SituacionLaboral.DESOCUPADO;
	            }
	            else if (rs.getString("situacionLaboral").equals("SUBOCUPADO")) {
	            	situacionLaboral = SituacionLaboral.SUBOCUPADO;
	            }
	            //cambiar fechanacimiento de date a String
	            String fechaNacimiento = rs.getString("fechaNacimiento");
	            //Arreglar lo de los barrios y eso
	            Barrio b = null;
	            b.setNombreBarrio(rs.getString("nombreCompleto"));
	            Persona p = new Persona(dni, nombreCompleto, fechaNacimiento, situacionLaboral, b);
	            solucion.add(p);
	        }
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
	    return solucion;
	}
    
	
	public void agregarPersonaxParametro(Persona p) {
		Connection c = null;
		String SQL = "INSERT INTO personas (dni, nombreCompleto, situacionLaboral, fechaNacimiento, Barrio_nombre) VALUES (?,?,?,?,?);";
		try {
			c = conectar.conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
	        stmt.setString(1, p.getDNI());
	        stmt.setString(2, p.getnombreCompleto());
	        stmt.setString(3, p.getsituacionLab().name());
	        stmt.setDate(4, java.sql.Date.valueOf(p.getFechaDeNacimiento()));
	        stmt.setString(5, p.getBarrio().getNombreBarrio());			
			stmt.executeUpdate();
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
	
	
	
	public void eliminarPersonaPorParametro (String dni) {
		Connection c = null;
		String SQL = "DELETE from comuna WHERE dni = ?";
		try {
			c = conectar.conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
			stmt.setString(1, dni);
			stmt.executeUpdate();
			System.out.println("Se elimino el registro con exito");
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
