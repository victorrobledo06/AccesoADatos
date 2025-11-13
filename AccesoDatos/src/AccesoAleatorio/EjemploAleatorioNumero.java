package AccesoAleatorio;

import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class EjemploAleatorioNumero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner leer = new Scanner(System.in);
		
		try {
			//Crear o abrir archivo para escribir
			
			RandomAccessFile archivo = new RandomAccessFile("numeros.txt", "rw");
			
			//Escribir datos en el archivo
			
			archivo.writeInt(1);//4byte
			archivo.writeDouble(5.5);//8byte
			
			archivo.writeInt(2);//
			archivo.writeDouble(7.7);//Segundo double
			
			archivo.writeInt(3);//
			archivo.writeDouble(9.9);//Tercer double
			
			//Variables
			int numPosicion;
			double valor;
			
			//Solicitar al usuario el nombre del archivo
			System.out.println("Introduce el orden de la nota a buscar: ");
			int numeroLeer = Integer.parseInt(leer.nextLine());
			
			//Ir al inicio del archivo
			archivo.seek(0);
			
			//Bucle para leer todos los datos
			try {
				while(true) {	
					numPosicion = archivo.readInt();
					valor = archivo.readDouble();
					if(numPosicion == numeroLeer) {
						System.out.println("Número encontrado: "+ numPosicion + ", valor: "+valor);
						break;
					}
					else {
						archivo.skipBytes(8);
					}
				}
			} catch (EOFException e) {
				// LLegamos al final del archivo
				System.out.println("Fin del archivo. ");
			}
			archivo.close();
			
			
			
		}catch(IOException e) {
			
		}
	
	}

}
