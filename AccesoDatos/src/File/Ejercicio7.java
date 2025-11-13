package File;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner leer = new Scanner(System.in);
		ArrayList<File> nombresFicheros = new ArrayList<>();
		
		System.out.println("Introduce nombres de ficheros o carpetas (escribe 'terminado' para finalizar): ");
		
		while(true) {
			
			String ruta = leer.nextLine();

			File fichero = new File(ruta);
			
			if(ruta.equalsIgnoreCase("terminado")) {
				break;
			}
			else {
				nombresFicheros.add(fichero);
			}
		}
		
		System.out.println("\nInformación de los ficheros/carpetas \n");
		
		for(File nombre : nombresFicheros) {
		
			
			String tipo = nombre.isDirectory() ? "Carpeta" : "Fichero";//Fichero o carpeta
			
		
				
				if(nombre.isDirectory()) {
					System.out.println("");
					
					
				}
				if(nombre.isFile()) {
					
					String permisos = nombre.canRead() ? "r" : "-" + (nombre.canWrite() ? "w" : "-") + (nombre.canExecute() ? "e" : "-");
					
					System.out.println("Nombre: "+nombre.getName() + " \nTipo: " + tipo + " \nPermisos: " +permisos);
					
					System.out.println(nombre.getAbsolutePath());
					System.out.println("Tamaño: "+nombre.length());
					
				}
				if(!nombre.exists()) {
					System.out.println("El fichero no existe");
				}
			}
			
			}
			
			
		}
	


