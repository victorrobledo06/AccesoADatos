package JAXB;

import java.io.File;
import java.util.Scanner;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import FicherosXML.Personas;

public class Ejercicio42 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner leer = new Scanner(System.in); 
		
		Libreria miLibreria = new Libreria();
		
		System.out.println("Introduce el nombre: ");
		
		miLibreria.setNombre(leer.nextLine());
		
		System.out.println("Introduce el lugar: ");
		
		miLibreria.setLugar(leer.nextLine());
		
		System.out.println("Introduce el código postal: ");
		miLibreria.setCp(Integer.parseInt(leer.nextLine()));
		
		System.out.println("---MENÚ DE GESTIÓN DE LIBROS---");
		
		boolean salir=false;
		while (salir==false) {
			System.out.println("Introduce 1 para añadir libro o 2 para salir: ");
			int i = Integer.parseInt(leer.nextLine());
			
			if (i==1) {
				Libro libro = new Libro();
				
				System.out.println("Introduce el título del libro: ");
				libro.setTitulo(leer.nextLine());
				
				System.out.println("Introduce el autor del libro: ");
				libro.setAutor(leer.nextLine());
				
				System.out.println("Introduce la editorial: ");
				libro.setEditorial(leer.nextLine());
				
				System.out.println("Introduce el isbn: ");
				libro.setIsbn(Integer.parseInt(leer.nextLine()));
				
				miLibreria.anadirLibro(libro);
				
				
			} else {
				salir=true;

			}
			
		}

		try {
			// Crear contexto JAXB
			JAXBContext jaxbContext = JAXBContext.newInstance(Libreria.class);
			Marshaller marshaller = jaxbContext.createMarshaller();
			// Configuración opcional para formato legible
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
			// Convertir objeto a XML y mostrar en consola
			marshaller.marshal(miLibreria, System.out);
			marshaller.marshal(miLibreria, new File("miLibreria.xml"));
			
			} catch (JAXBException e) {
			e.printStackTrace();
			}
	}

}
