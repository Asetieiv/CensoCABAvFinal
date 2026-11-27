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
import modelo.Comuna;

public class daoComuna {
	
    private Conectar conectar = new Conectar();
	

	public ArrayList<Comuna> consultar() {
	    Connection c = null;
	    String sql = "SELECT * from comuna";
	    ArrayList<Comuna> solucion = new ArrayList<>();
	    try {
	        c = conectar.conectar();
	        Statement stmt = c.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	            int numComuna = rs.getInt("numComuna");
	            String sede = rs.getString("sede");
	            ArrayList<Barrio> barrios = new ArrayList<>();
	            Comuna p = new Comuna(numComuna, sede, barrios);
	            solucion.add(p);
	            
	        }
	        stmt.close();
	        rs.close();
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
	
	
	
	
	public void actualizarComunaPorParametro(int numComuna, String sede, int nuevoNum) {
	    String sql = "UPDATE comuna SET numComuna = ?, sede = ? WHERE numComuna = ?";
	    try (Connection conexion = DriverManager.getConnection(conectar.getPath(), conectar.getUser(), conectar.getPsw())) {
	        PreparedStatement stmt = conexion.prepareStatement(sql);
	        stmt.setInt(1, nuevoNum);
	        stmt.setString(2, sede);
	        stmt.setInt(3, numComuna);
	        stmt.executeUpdate();
	        System.out.println("modificado con exito");
	        stmt.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

    
	public void eliminarComunaPorParametro (int numComuna) {
		Connection c = null;
		String SQL = "DELETE from comuna WHERE numComuna = ?";
		try {
			c = conectar.conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
			stmt.setInt(1,numComuna);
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
    
	

	public void agregarComunaxParametro(Comuna co) {
		Connection c = null;
		String SQL = "INSERT INTO comuna (sede, numComuna, cantidadBarrios) VALUES (?,?,?);";
		try {
			c = conectar.conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
	        stmt.setString(1, co.getSede());
	        stmt.setInt(2, co.getNumComuna());
	        stmt.setInt(3, co.cantidadDeBarrios());		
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
}
