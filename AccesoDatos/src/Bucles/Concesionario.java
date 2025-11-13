package Bucles;

import java.util.Scanner;

/*Crea una clase principal llamada Concesionario donde se instancian o crean 2 objetos de la
clase vehiculo (coche1 y moto1)
 - Para el objeto coche1 los datos se inicializaran llamando al constructor con parámetros
y le pasamos los datos directamente al constructor.
- Para el objeto moto1 los datos se inicializaran llamando al constructor por defecto (al
vacio) y pasaremos los datos utilizando los métodos setters de variables locales
declaradas en el método main.

*Continuamos con la clase principal anterior. Una vez que tenemos los 2 vehículos vamos a
mostrar los datos de cada uno de ellos por pantalla, para ello debes emplear los métodos:
- Para el coche1 los métodos get.
- Para el moto1 el método toString.
Una vez mostrados los datos llamaremos al método pvp de cada objeto. Pasándole el
beneficio que queramos pero comprendido entre 0 y 100.*/

public class Concesionario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner leer = new Scanner (System.in);
		
		Vehículos coche1 = new Vehículos ("0836", "Renault", 6000);
		Vehículos moto1 = new Vehículos ();
		
		moto1.setMarca("Opel");
		moto1.setMatricula("4456");
		moto1.setPrecio_compra(5000);
		
		System.out.println(moto1.toString());
		
		System.out.println("La marca de la moto es "+coche1.getMarca()+ " la matrícula es "+coche1.getMatricula()+" y el precio es "+coche1.getPrecio_compra());
		
		System.out.println("El precio final del coche es: "+coche1.pvp(50));
		System.out.println("El precio final de la moto es: "+moto1.pvp(20));

	}

}
