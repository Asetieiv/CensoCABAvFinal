package modelo;
import java.util.ArrayList;

public abstract class Barrio {
	
	//Variables
	private String nombreBarrio;
	private float superficie;
	private Comuna comuna;
	private ArrayList <Persona> personas = new ArrayList<>();

	
	//Métodos
	public abstract float densidadPoblacional();
	public abstract boolean indiceCriticidad();

	
	//Getters & Setters

	public ArrayList<Persona> getPersonas() {
		return personas;
	}
	public void setPersona(ArrayList<Persona> persona) {
		this.personas = persona;
	}
	public void setSuperficie(float superficie) {
		this.superficie = superficie;
	}
	public float getSuperficie() {
		return superficie;
	}
	public String getNombreBarrio() {
	    return nombreBarrio;
	}

	public void setNombreBarrio(String nombreBarrio) {
	    this.nombreBarrio = nombreBarrio;
	}

	public Comuna getComuna() {
	    return comuna;
	}

	public void setComuna(Comuna comuna) {
	    this.comuna = comuna;
	}
	
	
	
	
	public void agregarPersonas(Persona p) {
		personas.add(p);
	}
	
	//Esto, lo que nos permite hacer es que en el panel CrearPersona, no aparezca la dirección de memoria directamente en el comboBox de barrio,
	//sino que nos permite que aparezca el nombre del barrio. el toString es un metodo que sirve para definir como se muestra un objeto
	//cuando java necesita convertirlo en texto
	public String toString() {
	    return nombreBarrio;
	}
	
	//Constructor clase padre
	public Barrio (String nombreBarrio, float superficie, Comuna comuna, ArrayList <Persona> persona) {
		this.nombreBarrio = nombreBarrio;
		this.superficie = superficie;
		this.comuna = comuna;
		this.personas = persona;
		
	}
	
	
}