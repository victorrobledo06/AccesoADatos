package VentasSegundaMano;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.*;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.transform.Result;

public class Ej_04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try (ObjectInputStream ois = new ObjectInputStream (new FileInputStream("/home/diurno/Escritorio/ropa.dat"))){
			ListaProductos listaProductos = (ListaProductos) ois.readObject();
			
			JAXBContext jaxbContext = JAXBContext.newInstance(ListaProductos.class);
			Marshaller marshaller = jaxbContext.createMarshaller();
			// Configuración opcional para formato legible
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
			// Convertir objeto a XML y mostrar en consola
			marshaller.marshal(listaProductos, new File("/home/diurno/Escritorio/Ej_04.xml"));
			
		} catch (Exception e) {
			// TODO: handle exception
		}

	}

}
