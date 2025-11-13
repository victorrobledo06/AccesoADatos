package File;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class EjemploEscribirBinario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String nombreArchivo = "/home/diurno/Escritorio/Acceso a Datos/Binario/datos.bin";
		
		try (FileOutputStream fos = new FileOutputStream (nombreArchivo);
				DataOutputStream dos = new DataOutputStream(fos)){
			
			//Escribir algunos datos binarios
			dos.writeInt(123);//Escribir un entero
			dos.writeDouble(45.67);//Escribir un double
			dos.writeBoolean(true);//Escribir un booleano
			dos.writeUTF("Hola Mundo");//Escribir un String en UTF-8
			
			System.out.println("Datos escritos correctamente en " +nombreArchivo);
			
			
		}catch (IOException e) {
			e.printStackTrace();
		}
				

	}

}
