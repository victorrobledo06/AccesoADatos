package VentasSegundaMano;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class Ej_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try(ObjectInputStream ois = new ObjectInputStream (new FileInputStream("/home/diurno/Escritorio/ropa.dat"))) {
			ListaProductos listaProductos = (ListaProductos) ois.readObject();
			
			ObjectMapper mapeador = new ObjectMapper();
			mapeador.enable(SerializationFeature.INDENT_OUTPUT);
			
			mapeador.writeValue(new File("/home/diurno/Escritorio/Ej_05.json"), listaProductos);
			} catch (IOException e) {
			
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
	}

}
