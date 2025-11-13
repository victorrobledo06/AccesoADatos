package PruebaUnidad1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Ejercicio1 {

	public static void main(String[] args) {
		
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		
		try {
			Personas1 personas = mapper.readValue(new File("/home/diurno/Escritorio/Acceso a Datos/personas.json"), Personas1.class);
			System.out.println("Resultado: ");
			personas.mostrarPersonas();
			
			
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("/home/diurno/Escritorio/Acceso a Datos/personas1.obj"));
			oos.writeObject(personas);
			oos.close();			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
