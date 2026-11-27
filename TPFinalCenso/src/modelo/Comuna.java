package modelo;

import java.util.ArrayList;

public class Comuna {
	//Variables
	private int numComuna;
	private String sede;
	private ArrayList <Barrio> barrios = new ArrayList<>();
	
	//Métodos
	public boolean AtencionPrioritaria() {
		int contador = 0;
		for (Barrio b : barrios) {
			if (b.indiceCriticidad() == true) {
				contador = contador * 1;
			}
		}
		if (contador > barrios.size()) {
			return true;
		}
		else return false;
	}
	
	
	//Esto, lo que nos permite hacer es que en el panel CrearBarrios, no aparezca la dirección de memoria directamente en el comboBox de comunas,
	//sino que nos permite que aparezca el nombre de la sede. el toString es un metodo que sirve para definir como se muestra un objeto
	//cuando java necesita convertirlo en texto
	public String toString() {
	    return sede;
	}
	
	public void agregarBarrios (Barrio b) {
		barrios.add(b);
	}
	
	
	//getters y setters
	
	public void setNumComuna(int numComuna) {
		this.numComuna = numComuna;
	}
	public void setSede(String sede) {
		this.sede = sede;
	}
	
	public ArrayList<Barrio> getBarrios() {
		return barrios;
	}
	public int getNumComuna() {
		return numComuna;
	}
	public String getSede() {
		return sede;
	}
	
	public int cantidadDeBarrios() {
		return barrios.size();
	}
	
	//Constructor
	public Comuna(int numComuna, String sede, ArrayList<Barrio> barrios) {
		super();
		this.numComuna = numComuna;
		this.sede = sede;
		this.barrios = barrios;
	}
}
