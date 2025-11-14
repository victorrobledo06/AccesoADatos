package VentasSegundaMano;

import java.awt.List;
import java.io.Serializable;
import java.util.ArrayList;

import javax.xml.bind.annotation.XmlRootElement;

import PruebaUnidad1.Persona1;

@XmlRootElement
public class ListaProductos implements Serializable{
	
	private ArrayList<Productos> listaProductos = new ArrayList<Productos>();

	public ListaProductos() {
		
	}

	public ListaProductos(ArrayList<Productos> listaProductos) {
		super();
		this.listaProductos = listaProductos;
	}

	public ArrayList<Productos> getListaProductos() {
		return listaProductos;
	}

	public void setListaProductos(ArrayList<Productos> listaProductos) {
		this.listaProductos = listaProductos;
	}
	
	public void mostrarProductos() {
		for (Productos p : listaProductos)
			System.out.println(p);
	}

}