package File;

import java.io.File;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner leer = new Scanner (System.in);
		
		System.out.println("Introduce una ruta carpeta: ");
		
		String ruta = leer.nextLine();
		
		File carpeta = new File (ruta);
		
		if(carpeta.exists()) {
		
		if (carpeta.isDirectory()) {
			System.out.println("Contenido de C: "+ruta);//Hijos de la carpeta
			
			for (File f : carpeta.listFiles()) {//Mostrar los datos
				System.out.println(f.getName());
				
				String tipo = f.isDirectory() ? "Carpeta" : "Fichero";//Fichero o carpeta
				
				String permisos = f.canRead() ? "r" : "-" + (f.canWrite() ? "w" : "-") + (f.canExecute() ? "e" : "-");
				
				System.out.println("Nombre: "+f.getName() + " Tipo: " + tipo + " Permisos: " +permisos);
						
				
			}
			
		} else {
			System.out.println("No es carpeta. ");

		}
		
	}

}
}