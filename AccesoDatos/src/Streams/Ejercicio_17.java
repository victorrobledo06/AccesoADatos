package Streams;

import java.io.*;
import java.util.*;

public class Ejercicio_17 {


    public static void main(String[] args) {
        String nombreFichero = "datos.bin"; 
        List<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
            return;
        }

        // Mostrar el contenido 
        System.out.println("Contenido del fichero:");
        for (int i = 0; i < lineas.size(); i++) {
            System.out.println((i + 1) + ": " + lineas.get(i));
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("\n¿Qué línea desea modificar? ");
        int numLinea = sc.nextInt();
        sc.nextLine(); 

        if (numLinea < 1 || numLinea > lineas.size()) {
            System.out.println("Número de línea no válido.");
            sc.close();
            return;
        }

        System.out.println("Escribe la modificación: ");
        String nuevaLinea = sc.nextLine();

        // Modificar la línea
        lineas.set(numLinea - 1, nuevaLinea);

        // Guardar cambios
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreFichero))) {
            for (String l : lineas) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero: " + e.getMessage());
            sc.close();
            return;
        }

   
        System.out.println("\nFichero modificado correctamente. Contenido actualizado:");
        for (int i = 0; i < lineas.size(); i++) {
            System.out.println((i + 1) + ": " + lineas.get(i));
        }

        sc.close();
    }
}
