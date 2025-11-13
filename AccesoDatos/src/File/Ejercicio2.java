package File;

import java.io.File;
import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		/* Pedir por teclado una ruta de fichero o carpeta y mostrar si lo que se ha introducido existe,
		si es un fichero o una carpeta y el tamaño.*/
		
		Scanner leer = new Scanner (System.in);
		
		System.out.println("Introduce el nombre de una ruta o de una carpeta. ");
		
		String ruta = leer.nextLine();
		
		File fichero = new File(ruta);
		
		try {
			if (fichero.exists()) {
				
				if(fichero.isDirectory()) {
				System.out.println("Es una carpeta. ");
				System.out.println("Tamaño: "+fichero.length());
				
				}
				else if(fichero.isFile()) {
				System.out.println("Es una ruta. ");
				System.out.println("Tamaño: "+fichero.length());
				}
			}
		} catch (Exception e) {
			
		}

	
	}
}
