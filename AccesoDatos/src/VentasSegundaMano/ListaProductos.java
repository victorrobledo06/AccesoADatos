package VentasSegundaMano;

import java.io.Serializable;
import java.util.ArrayList;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement
public class ListaProductos implements Serializable{
	
	private ArrayList<Productos> listaProductos = new ArrayList<Productos>();

	public ListaProductos() {
		
	}

	public ListaProductos(ArrayList<Productos> listaProductos) {
		this.listaProductos = listaProductos;
	}
	@XmlElementWrapper(name = "listaProductos")
	@XmlElement(name = "Producto")

	public ArrayList<Productos> getListaProductos() {
		return listaProductos;
	}

	public void setListaProductos(ArrayList<Productos> listaProductos) {
		this.listaProductos = listaProductos;
	}
	
	public void anadirProducto(Productos p) {
		listaProductos.add(p);
	}
	
	public void mostrarProductos() {
		for (Productos p : listaProductos)
			System.out.println(p);
	}

}