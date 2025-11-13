package FicherosXML;

import java.io.File;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import Objetos.Alumno;

public class Ejercicio37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner leer = new Scanner(System.in);

		TreeSet<Alumno> listaAlumnos = new TreeSet<>(Comparator.comparingInt(Alumno::getExpediente));

		boolean salida = false;

		while (salida == false) {
			System.out.println("Introduce 1.- Añadir alumno. / Introduce 0.- Salir");
			int valor = leer.nextInt();

			if (valor == 1) {
				Alumno alumno = new Alumno();

				System.out.println("Introduce el número de expediente: ");
				alumno.setExpediente(leer.nextInt());
				leer.nextLine();

				System.out.println("Introduce el nombre del alumno: ");
				alumno.setNombre(leer.nextLine());

				System.out.println("Introduce la nota del alumno: ");
				alumno.setNota(leer.nextDouble());
				leer.nextLine();

				listaAlumnos.add(alumno);

			} else {
				salida = true;
			}
			
		}
		
		try {
			// Creamos la factoría
			DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
			// Creamos el DocumentBuilder
			DocumentBuilder db = factoria.newDocumentBuilder();
			// Creamos un DOM vacío
			Document documento = db.newDocument();
			// Establecemos la versión
			documento.setXmlVersion("1.0");

			Element raiz = documento.createElement("Alumnos");

			documento.appendChild(raiz);

			for (Alumno alumno : listaAlumnos) {
				Element elementoAlumno = documento.createElement("Alumno");

				raiz.appendChild(elementoAlumno);

				Element expediente = documento.createElement("Expediente");

				elementoAlumno.appendChild(expediente);

				expediente.appendChild(documento.createTextNode(String.valueOf(alumno.getExpediente())));

				Element nombreAlumno = documento.createElement("Nombre");

				elementoAlumno.appendChild(nombreAlumno);

				nombreAlumno.appendChild(documento.createTextNode(String.valueOf(alumno.getNombre())));

				Element nota = documento.createElement("Nota");

				elementoAlumno.appendChild(nota);

				nota.appendChild(documento.createTextNode(String.valueOf(alumno.getNota())));

			}

			// 1.Crear una fuente/origen con el árbol DOM
			DOMSource fuente = new DOMSource(documento);
			// 2.Crear el destino de la transformación:
			StreamResult ficheroXML = new StreamResult(new File("notasAlumno.xml"));

			// 2.1.Si queremos mostrar por consola
			StreamResult consola = new StreamResult(System.out);
			
			// 3.Crear un transformador:
			Transformer t = TransformerFactory.newInstance().newTransformer();
			
			// 4.Mejoramos el forma
			t.setOutputProperty(OutputKeys.INDENT, "yes");
			t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
			
			// 5.Transformar la fuente en el resultado
			t.transform(fuente, ficheroXML);
			
			// 5.1. Si queremos mostrar por consola
			t.transform(fuente, consola);
			
		} catch (Exception e) {
			// TODO: handle exception
		}

	}

}
