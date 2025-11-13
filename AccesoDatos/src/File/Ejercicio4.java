package File;

import java.io.File;
import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner leer = new Scanner(System.in);

		System.out.println("Introduce el nombre de la carpeta");

		String ruta = leer.nextLine();

		File carpeta = new File(ruta);

		if (carpeta.exists()) {
			System.out.println("La carpeta ya ha sido creada");
			
		} else if (carpeta.mkdir()) {
			System.out.println("Carpeta creada con éxito");

		} else {
			System.out.println("Error al crear la carpeta");
		}

	}

}
