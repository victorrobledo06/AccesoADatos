package Condicionales;

import java.util.Scanner;

public class Ejercicio11 {

	public static void main(String[] args) {
		// Pedir un número del 1 al 7 e indicar el día de la semana

		
		System.out.println("Introduce un número del 1 al 7. ");
		
		Scanner leer = new Scanner (System.in);
		
		int num = leer.nextInt();
		
		switch (num) {
		case 1:
			System.out.println("Lunes");
			
			break;
			
		case 2:
			System.out.println("Martes");
			break;
			
		case 3:
			System.out.println("Miércoles");
			break;
			
		case 4:
			System.out.println("Jueves");
			
			break;
		case 5:
			System.out.println("Viernes");
			
			break;
		case 6:
			System.out.println("Sábado");
			
			break;
		case 7:
			System.out.println("Domingo");

		default:
			System.out.println("Número no válido");
			break;
		}
		
		
		
		
	}

}
