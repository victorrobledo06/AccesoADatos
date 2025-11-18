package VentasSegundaMano;


import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;

public class Ej_02 {

	public static void main(String[] args) {


		        // 1. Leer ropa.dat (lista de objetos)
		        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("/home/diurno/Escritorio/ropa.dat"))) {
		        	
		            ListaProductos listaProductos = (ListaProductos) ois.readObject();
		            
		            ArrayList<Productos> resultado = listaProductos.getListaProductos();
		            
		            RandomAccessFile archivo = new RandomAccessFile("/home/diurno/Escritorio/precio.dat", "rw");
		            for(Productos p : resultado) {
		            	
		            	// Escritura en el fichero
		                archivo.writeInt(p.getId());              // 20 bytes
		                archivo.writeInt(p.getPrecio());  // 8 bytes
		                archivo.writeInt(p.getCoste());   // 8 bytes
		                archivo.writeInt(p.getDescuento()); // 8 bytes
		            }
		        } catch (Exception eof) {
		            //Legamos al final del archivo
		        	System.out.println("El archivo no existe ");

		            	
           }


	}
}
