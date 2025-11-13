package Colecciones;

import java.util.HashSet;

public class Ejercicio31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<String> profesores= new HashSet<String>();
		
		profesores.add("Ramon");
		profesores.add("Luis");
		profesores.add("Javier");
		profesores.add("Lucas");
		profesores.add("Andres");
		
		for (String p : profesores) {
			
			System.out.println(p);
			
		}


	}

}
