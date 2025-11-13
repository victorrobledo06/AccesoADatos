package Condicionales;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		/* Pedir la calificación numérica y decir si es un sobresaliente, notable, bien, suficiente o
		insuficiente (usando el if)*/

		
		System.out.println("Introduce tu calificación. ");
		
		Scanner leer = new Scanner (System.in);
		
		int nota = leer.nextInt();
		
		if(nota < 5) {
			
		System.out.println("La calificación es insuficiente. ");
	}
		if(nota >= 5 && nota <6) {
			System.out.println("La calificación es suficiente. ");
		}
		
		if(nota >= 6 && nota <7) {
			System.out.println("La calificación es bien. ");
		}
		
		if(nota >= 7 && nota <9) {
			System.out.println("La calificación es notable. ");
		}
		
		if(nota >= 9 && nota <=10) {
			System.out.println("La calificación es sobresaliente. ");
		}
		
		

}
}