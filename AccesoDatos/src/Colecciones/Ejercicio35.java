package Colecciones;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio35 {

	public static void main(String[] args) {
		/*
		 * Crea una aplicación con un menú de operaciones que nos permita trabajar uno
		 * de los ejercicios anteriores. 1.- Añadir elemento 2.- Borrar elemento 3.-
		 * Listar 4.- Salir
		 */

		ArrayList<String> ListaNombres = new ArrayList<String>();

		boolean encendido = true;

		String opcion;

		Scanner leer = new Scanner(System.in);

		do {
			System.out.println("Menú: ");
			System.out.println("-------------------");
			System.out.println("1.- Añadir elemento \n2.- Borrar elemento \n3.- Listar \n4.- Salir");

			opcion = leer.nextLine().toUpperCase();

			switch (opcion) {
			case "1":
				System.out.println("Introduce el elemento que quieres añadir: ");
				String incorpora = leer.nextLine();
				ListaNombres.add(incorpora);

				break;

			case "2":
				System.out.println("Introduce el elemento que quieras borrar");
				String borrar = leer.nextLine();

				if (ListaNombres.contains(borrar)) {
					ListaNombres.remove(borrar);
				} else
					System.out.println("Introduce un nombre que se encuentre en la lista");
				break;

			case "3":
				for (String l : ListaNombres) {

					System.out.println(l);

				}
				break;

			case "4":

				System.out.println("Has salido del sistema");
				break;

			default:
				System.out.println("Opción no válida");

			}

		} while (!opcion.equals("4"));
	}
}

