package File;

import java.io.File;
import java.io.IOException;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			File fichero = new File("Ejemplo1");
			if (fichero.createNewFile()) {
				System.out.println("Fichero creado");
				System.out.println(fichero.getAbsolutePath());
			} else {
				System.out.println("Ya se ha creado el nuevo fichero");

			}
		} catch (IOException e) {
			System.out.println("Error.");
		}

	}

}
