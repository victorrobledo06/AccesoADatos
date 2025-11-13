package JAXB;

import java.util.ArrayList;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement

public class Libreria {
	
	ArrayList<Libro> listaLibro = new ArrayList<Libro>();
	
	String nombre, lugar;
	int cp;
	
	public Libreria() {
		super();
	}
	
	@XmlElementWrapper(name ="listaLibro")
	@XmlElement(name="Libro")
	public ArrayList<Libro> getListaLibro() {
		return listaLibro;
	}

	public void setListaLibro(ArrayList<Libro> listaLibro) {
		this.listaLibro = listaLibro;
	}
	@XmlAttribute
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	@XmlAttribute
	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}
	@XmlAttribute
	public int getCp() {
		return cp;
	}

	public void setCp(int cp) {
		this.cp = cp;
	}
	
	
	public void anadirLibro(Libro l) {
		this.listaLibro.add(l);
	}
	
	

}
