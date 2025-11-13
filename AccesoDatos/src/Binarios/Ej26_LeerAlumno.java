package Binarios;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import Bucles.Alumno;

public class Ej26_LeerAlumno {

    public static void main(String[] args) {
        try {
            FileInputStream fileIn = new FileInputStream("empleado.bin");
            ObjectInputStream in = new ObjectInputStream(fileIn);

            Alumno alumnoLeido = (Alumno) in.readObject();

            in.close();
            fileIn.close();

            System.out.println("Objeto Alumno leído desde empleado.bin:");
            System.out.println(alumnoLeido.toString());

        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Alumno alumno = new Alumno("55555555M", "Víctor Robledo", 1600.6);

		// Guardar el objeto en el fichero empleado.bin
		try {
			FileOutputStream fileOut = new FileOutputStream("empleado.bin");
			ObjectOutputStream out = new ObjectOutputStream(fileOut);
			
			out.writeObject(alumno);
			out.close();
			fileOut.close();
			System.out.println("Objeto Alumno guardado correctamente en empleado.bin");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
    }

