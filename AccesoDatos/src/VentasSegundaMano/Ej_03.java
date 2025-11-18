package VentasSegundaMano;

import java.io.RandomAccessFile;
import java.util.Scanner;

public class Ej_03 {

	public static void main(String[] args) {

		        Scanner leer = new Scanner(System.in);

		        System.out.print("Introduce el ID del producto: ");
		        int nuevID = leer.nextInt();
		        
		        boolean encontrado = false;

		        try  {
		        	RandomAccessFile raf = new RandomAccessFile("/home/diurno/Escritorio/precio.dat", "r");
		        	
		        	while (raf.getFilePointer() < raf.length()) {
		        		int id = raf.readInt();
		        		int precio = raf.readInt();
		        		int coste = raf.readInt();
		        		int descuento = raf.readInt();
		        		
		        		if (id == nuevID) {
		        			double beneficio = precio - (precio*descuento/100)-coste;
		        			System.out.println("ID: "+id);
		        			System.out.println("Precio: "+precio);
		        			System.out.println("Coste: "+coste);
		        			System.out.println("Descuento: "+descuento);
		        			System.out.println("Beneficio: "+beneficio);
		        			encontrado=true;
		        			break;	
		        		}
		        	}
		        	if(!encontrado) {
		        		System.out.println("El Id no se ha encontrado");
		        	}

		        } catch (Exception e) {
		        }

		    }
	
	
	}
