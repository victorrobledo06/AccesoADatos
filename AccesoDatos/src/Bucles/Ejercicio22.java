package Bucles;

public class Ejercicio22 {

	public static void main(String[] args) {
		// Crea un array con cinco números enteros y muestra después su contenido

	int[] numeros = {8,10,23,45,76};
	
	System.out.println("Usando un for clásico: ");
	for (int i = 0; i < numeros.length; i++){
		System.out.println("Elemento en posición " + i + ": " +numeros[i]);
	}
	
	System.out.println("Usando un for-each: ");
	for (int num : numeros) {
		System.out.println(num);
	}
	
	}

}
