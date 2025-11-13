package Condicionales;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		/* Pedir la calificación numérica y decir si es un sobresaliente, notable, bien, suficiente o
		insuficiente (usando el swicth)*/
		
System.out.println("Introduce tu calificación. ");
		
		Scanner leer = new Scanner (System.in);
		
		int nota = leer.nextInt();
		
		switch (nota) {
		case 0,1,2,3,4:
			
			System.out.println("La calificación es insuficiente");
			
			break;
		
		case 5:
			
			System.out.println("La calificación es suficiente");
			
			break;
			
		case 6: 
			
			System.out.println("La calificación es bien");
			
			break;
			
		case 7,8: 
			
			System.out.println("La calificación es notable");
			
			break;
			
		case 9,10: 
	
			System.out.println("La calificación es sobresaliente");
	
			break;

		default:
			break;
		}

	}

}
