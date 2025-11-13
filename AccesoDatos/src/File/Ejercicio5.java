package File;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner leer = new Scanner(System.in);

		System.out.println("Introduce el nombre del nuevo fichero: ");

		String ruta = leer.nextLine();

		File fichero = new File(ruta);

		try {
			if (fichero.exists()) {
				System.out.println("El fichero ya existe");
			} else if (fichero.createNewFile()) {
				System.out.println("Fichero " + fichero.getName() + " creado con éxito");
			} else {
				System.out.println("Error al crear el fichero");
			}

		} catch (IOException e) {
			System.out.println("El fichero ya existe");
		}

	}

}
