package PruebaUnidad1;

import java.io.File;
import java.util.Scanner;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import FicherosXML.Personas;
import JAXB.Libreria;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

			try {
			//Instanciar un contexto de la clase JAXBContext con la clase RootElement
			 JAXBContext contexto = JAXBContext.newInstance(Personas1.class);
			 //Crear un unmarshaller que convierte el XML en JavaBeans.
			 Unmarshaller um = contexto.createUnmarshaller();
			 // la deserialización llamando al método unmarshal del marshaller.
			 Personas1 listaPersonas  = (Personas1) um.unmarshal(new File("personas.xml"));
			 
			 listaPersonas.mostrarPersonas();
			} catch (JAXBException e) {
			 e.printStackTrace();
			 }
			 }

}
