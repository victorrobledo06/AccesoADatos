package JAXB;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

public class Ejercicio43 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			//Instanciar un contexto de la clase JAXBContext con la clase RootElement
			 JAXBContext contexto = JAXBContext.newInstance(Libreria.class);
			 //Crear un unmarshaller que convierte el XML en JavaBeans.
			 Unmarshaller um = contexto.createUnmarshaller();
			 //Realizar la deserialización llamando al método unmarshal del marshaller.
			 Libreria miLibreria = (Libreria) um.unmarshal(new File("miLibreria.xml"));
			 System.out.println("Libreria "+miLibreria.getNombre()+" Población "+miLibreria.getLugar()+" Código postal "+miLibreria.getCp());
			 System.out.println("\n	Libros disponibles: \n");
			 
			 for (Libro l : miLibreria.getListaLibro()) {
				System.out.println("Título "+l.getTitulo()+" Autor "+l.getAutor()+" Editorial "+l.getEditorial()+" Isbn "+l.getIsbn());
			}
			 
			} catch (JAXBException e) {
			 e.printStackTrace();
			 }

	}

}
