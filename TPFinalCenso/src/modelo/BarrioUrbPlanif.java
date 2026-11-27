package modelo;

import java.util.ArrayList;

public final class BarrioUrbPlanif extends Barrio {
	//Variables
	private boolean tieneConexionFormal;
	private float numLey;
	
	//Métodos
	public float densidadPoblacional() {
		float densidad = (getPersonas().size()/getSuperficie());
		return densidad;
	}
	
	public boolean indiceCriticidad() {
		if (tieneConexionFormal == false) {
			return true;
		}
		else return false;
	}

	//getters y setters
	public boolean getTieneConexionFormal() {
	    return tieneConexionFormal;
	}

	public float getNumLey() {
	    return numLey;
	}
	
	
	public void setTieneConexionFormal(boolean tieneConexionFormal) {
	    this.tieneConexionFormal = tieneConexionFormal;
	}

	public void setNumLey(float numLey) {
	    this.numLey = numLey;
	}
	//Constructor de clase hija
	public BarrioUrbPlanif(String nombreBarrio, float superficie, Comuna comuna, ArrayList <Persona> persona,float numLey,boolean tieneConexionFormal) {
		super (nombreBarrio, superficie, comuna, persona);
		this.numLey = numLey;
		this.tieneConexionFormal = tieneConexionFormal;
		this.numLey = numLey;
	}
}
