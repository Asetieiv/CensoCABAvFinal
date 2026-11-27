package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conectar {
	private String user = "root";
	private String psw = "admin";
	private String path = "jdbc:mysql://localhost:3306/censocabatp";



	public Connection conectar() {
	    Connection c = null;
	    try {
	        c = DriverManager.getConnection(path, user, psw);
	        System.out.println("Se conect�");
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return c;
	}
	
	//getters y setters
	public String getUser() {
		return user;
	}
	public String getPath() {
		return path;
	}
	public String getPsw() {
		return psw;
	}
}
