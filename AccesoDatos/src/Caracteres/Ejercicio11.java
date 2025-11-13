package Caracteres;

import java.io.File;
import java.util.Scanner;

public class Ejercicio11 {

	public static void main(String[] args) {
		/*Realiza un programa que cree un fichero y añada un texto. El programa pedirá el nombre
		del fichero y el texto.*/
		
		Scanner leer = new Scanner(System.in);
		
		System.out.println("Introduce el nombre del fichero: ");
		String nombre = leer.nextLine();
		
		File fichero = new File (nombre);
		
		try {
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
	}

}
