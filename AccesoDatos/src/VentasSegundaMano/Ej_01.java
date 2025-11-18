package VentasSegundaMano;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class Ej_01 {

	public static void main(String[] args) {
		
		Scanner leer = new Scanner (System.in);

		        try  {
		        	
		        	BufferedReader br = new BufferedReader(new FileReader("/home/diurno/Escritorio/ropa.csv"));

		            String linea;
		            
		            ListaProductos listaProductos = new ListaProductos();
		            
		            while ((linea = br.readLine()) != null) {

		                // Dividimos la línea usando el carácter ;
		                String[] datos = linea.split(";");

		                // Convertimos los datos a los tipos correctos
		                Productos producto = new Productos();
		                producto.setId(Integer.parseInt(datos[0]));
		                producto.setNombre(datos[1]);
		                producto.setTalla(datos[3]);
		                producto.setColor(datos[4]);
		                producto.setStock(Integer.parseInt(datos[6]));
		                producto.setPrecio(Integer.parseInt(datos[7]));
		                producto.setCoste(Integer.parseInt(datos[8]));
		                producto.setEstado(datos[9]);
		                producto.setDescuento(Integer.parseInt(datos[10]));
	

		                listaProductos.anadirProducto(producto); // Añadimos el objeto a la lista
		            }
		            
		            ObjectOutputStream fich = new ObjectOutputStream(new FileOutputStream("/home/diurno/Escritorio/ropa.dat",true));
			            fich.writeObject(listaProductos);
			            
			            System.out.println("ropa.dat ha sido creado correctamente");

		        } catch (Exception e) {
		            System.out.println("Error guardando el archivo binario: " + e.getMessage());
		        }
		    }


	}

