package File;

import java.io.*;
import java.util.Scanner;

public class Ejercicio23_24 {

	public static void main(String[] args) {
		Scanner leer = new Scanner(System.in);
		String nombreFichero = "alumnos.dat";

		System.out.println("=== GESTIÓN DE ALUMNOS ===");
		System.out.println("1. Crear fichero con alumnos");
		System.out.println("2. Mostrar registros del fichero");
		System.out.print("Elige una opción (1 o 2): ");
		int opcion = leer.nextInt();
		leer.nextLine(); // limpiar buffer

		switch (opcion) {
		case 1:
			crearFichero(nombreFichero, leer);
			break;
		case 2:
			mostrarFichero(leer);
			break;
		default:
			System.out.println("Opción no válida.");
		}

		leer.close();
	}

	// 1️Crear fichero con datos de alumnos

	public static void crearFichero(String nombreFichero, Scanner leer) {
		try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(nombreFichero))) {
			char continuar;
			do {
				System.out.print("Introduce el número de expediente: ");
				int expediente = leer.nextInt();
				leer.nextLine(); // limpiar buffer

				System.out.print("Introduce el nombre del alumno: ");
				String nombre = leer.nextLine();

				System.out.print("Introduce la nota del alumno: ");
				double nota = leer.nextDouble();
				leer.nextLine(); // limpiar buffer

				// Escribir en el fichero: expediente, nota, nombre+\n
				dos.writeInt(expediente);
				dos.writeDouble(nota);
				dos.writeChars(nombre + "\n");

				System.out.print("¿Desea añadir otro alumno? (s/n): ");
				continuar = leer.nextLine().toLowerCase().charAt(0);

			} while (continuar == 's');

			System.out.println("\nFichero '" + nombreFichero + "' creado correctamente.");

		} catch (IOException e) {
			System.out.println("Error al escribir el fichero: " + e.getMessage());
		}
	}


	// 2️ Mostrar registros del fichero

	public static void mostrarFichero(Scanner leer) {
		System.out.print("Introduce la ruta del fichero: ");
		String ruta = leer.nextLine();

		try (DataInputStream dis = new DataInputStream(new FileInputStream(ruta))) {
			System.out.println("\n--- CONTENIDO DEL FICHERO ---\n");

			while (true) {
				int expediente = dis.readInt();
				double nota = dis.readDouble();

				// Leer nombre carácter a carácter
				StringBuilder nombre = new StringBuilder();
				char c;
				while ((c = dis.readChar()) != '\n') {
					nombre.append(c);
				}

				System.out.println("Expediente: " + expediente + " Nota: " + nota + " Nombre: " + nombre.toString());
			}

		} catch (EOFException e) {
			System.out.println("\n--- Fin del fichero ---");
		} catch (IOException e) {
			System.out.println("Error al leer el fichero: " + e.getMessage());
		}
	}
}
