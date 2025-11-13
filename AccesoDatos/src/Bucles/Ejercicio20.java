package Bucles;

import java.util.Scanner;

public class Ejercicio20 {

	public static void main(String[] args) {
		/* Escribe un programa que permita al usuario adivinar un número entre 1 y 100. El programa
		debe guiar al usuario diciéndole si el número es mayor o menor que el que ingresó*/
		
		Scanner leer = new Scanner (System.in);
		
		int aleatorio = (int)(Math.random()*100)+1;
		
		System.out.println(aleatorio);
		
		int num = 0;
		
		do {
			
			do {
				try {
					System.out.println("Introduce un número a adivinar del 1 al 100: ");
					num = leer.nextInt();
					
					
				} catch(Exception e) {
					System.out.println("Esta opción no es válida");
					leer.nextLine();
				}
			}while(num < 1 || num > 100);
		
		
		
		if (num < 1 || num > 100) {
			System.out.println("Introduce un número entre el 1 y el 100 ");
		}
		else if (num < aleatorio) {
			System.out.println("El número a adivinar es mayor. ");
		}
		else if (num > aleatorio) {
			System.out.println("El número a adivinar es menor. ");
		} else {
			System.out.println("Has adivinado el número. ");
		}
		
		}while (num != aleatorio);
		

	


		}
	}


