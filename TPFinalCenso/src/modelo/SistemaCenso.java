package modelo;

import java.util.ArrayList;

public class SistemaCenso {
	//Variables
	private ArrayList <Comuna> comunas = new ArrayList<>();
	
	public SistemaCenso( ArrayList <Comuna> comunas) {
		this.comunas = comunas;
	}

	//Metodos
	public ArrayList <Comuna> atencionPrioriCom() {
		ArrayList <Comuna> comunAtencionPriori = new ArrayList<>();
		for (Comuna c : comunas) {
			if (c.AtencionPrioritaria() == true) {
				comunAtencionPriori.add(c);
			}
		}
		return comunAtencionPriori;
	}
	
	//Agregar comunas
	
	public void agregarComunas(Comuna comuna) {
		comunas.add(comuna);
	}
	
	public ArrayList <Comuna> getComunas(){
		return comunas;
	}
}
