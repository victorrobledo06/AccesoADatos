package Streams;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio_16 {

	public static void main(String[] args) {
		/*Realiza un programa que permita borrar los datos de un fichero. El programa mostrará el
fichero y pedirá al usuario qué línea quiere borrar. El usuario introducirá un número de
línea, modificará el fichero y mostrará el fichero modificado.*/
		
		Scanner leer = new Scanner(System.in);
		

		
		System.out.print("Introduce la ruta completa del archivo: ");
		String nombreFichero = leer.nextLine();

		
		try {
			List<String> lineas = new ArrayList<>();
			File archivo = new File(nombreFichero);
			
			if(!archivo.exists()) {
				System.out.println("El archivo no existe. Creando uno nuevo... ");
				archivo.createNewFile();
			}
			BufferedReader br = new BufferedReader (new FileReader(archivo));
			String linea;
			while((linea = br.readLine()) != null) {
				lineas.add(linea);
			}
			br.close();
			
			//Mostrar contenido enumerado
			
			if(lineas.isEmpty()) {
				System.out.println("El fichero está vacío. ");
				leer.close();
				return;
			}
			
			System.out.println("\nContenido del fichero --- ");
			for(int i = 0; i<lineas.size();i++) {
				System.out.println((i + 1)+ " . " + lineas.get(i));
			}
			
			//Pedir linea a borrar.
			System.out.println("\nIntroduce el número de línea que quieres borrar: ");
			int numeroLinea = leer.nextInt();
			
			if(numeroLinea < 1 || numeroLinea > lineas.size()) {
				System.out.println("Número de línea no válido");
				leer.close();
				return;
			}
			
			//Eliminar la línea
			lineas.remove(numeroLinea - 1);
			
			//Escribir de nuevo el fichero sin esa línea
			
			BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
			for (String l : lineas) {
				bw.write(l);
				bw.newLine();
			}
			bw.close();
			
			//Mostrar el nuevo contenido
			
			System.out.println("\nFichero modificado ---");
			for (int i = 0; i<lineas.size();i++) {
				System.out.println((i+1)+". "+ lineas.get(i));
			}	
			
		} catch (IOException e) {
			System.out.println("Error al acceder al fichero: "+ e.getMessage());
		}finally {
			leer.close();
		}
		
		

	}

}
