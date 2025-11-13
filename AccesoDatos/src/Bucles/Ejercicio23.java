package Bucles;

import Objetos.Persona;

public class Ejercicio23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Persona p [] = new Persona [5];
		
		Persona p1 = new Persona("Víctor","Robledo","67953906Z",19, "Soltero");
		Persona p2 = new Persona ("Daniel", "Moreno", "23087652K",20,"Casado");
		Persona p3 = new Persona("Javier","Rodriguez","02353906M",31, "Soltero");
		Persona p4 = new Persona ("Samuel", "Jimenez", "95862541L",28,"Casado");
		Persona p5 = new Persona("Manuel","Losada","95625184U",29, "Soltero");
	
		p[0] = p1;
		p[1] = p2;
		p[2] = p3;
		p[3] = p4;
		p[4] = p5;
		
		for (Persona m : p) {
			System.out.println(m.toString());
		}

	}

}
