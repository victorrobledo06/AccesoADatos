package Binarios;


import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import Bucles.Alumno;

public class Ejercicio27 {

    private static final String FICHERO = "empleados.bin";

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== GESTIÓN DE EMPLEADOS =====");
            System.out.println("1. Dar de alta empleado");
            System.out.println("2. Buscar empleado por DNI");
            System.out.println("3. Listar empleados");
            System.out.println("4. Borrar empleado por DNI");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leer.nextInt();
            leer.nextLine(); 
            switch (opcion) {
                case 1:
                    altaEmpleado(leer);
                    break;
                case 2:
                    buscarEmpleado(leer);
                    break;
                case 3:
                    listarEmpleados();
                    break;
                case 4:
                    borrarEmpleado(leer);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 5);

        leer.close();
    }

        // MÉTODOS PRINCIPALES DE GESTIÓN
    
    private static void altaEmpleado(Scanner leer) {
        System.out.print("Introduce el DNI: ");
        String dni = leer.nextLine();

        System.out.print("Introduce el nombre: ");
        String nombre = leer.nextLine();

        System.out.print("Introduce el sueldo: ");
        double sueldo = leer.nextDouble();
        leer.nextLine(); 

        Alumno nuevo = new Alumno(dni, nombre, sueldo);

        List<Alumno> empleados = leerEmpleados();
        empleados.add(nuevo);
        guardarEmpleados(empleados);

        System.out.println("Empleado dado de alta correctamente.");
    }

    private static void buscarEmpleado(Scanner leer) {
        System.out.print("Introduce el DNI del empleado a buscar: ");
        String dni = leer.nextLine();

        List<Alumno> empleados = leerEmpleados();
        boolean encontrado = false;

        for (Alumno e : empleados) {
            if (e.getDni().equalsIgnoreCase(dni)) {
                System.out.println("Empleado encontrado: " + e.toString());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ningún empleado con ese DNI.");
        }
    }

    private static void listarEmpleados() {
        List<Alumno> empleados = leerEmpleados();

        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
        } else {
            System.out.println("\n--- LISTADO DE EMPLEADOS ---");
            for (Alumno e : empleados) {
                System.out.println(e.toString());
            }
        }
    }

    private static void borrarEmpleado(Scanner leer) {
        System.out.print("Introduce el DNI del empleado a borrar: ");
        String dni = leer.nextLine();

        List<Alumno> empleados = leerEmpleados();
        boolean eliminado = false;

        Iterator<Alumno> it = empleados.iterator();
        while (it.hasNext()) {
            Alumno e = it.next();
            if (e.getDni().equalsIgnoreCase(dni)) {
                it.remove();
                eliminado = true;
                break;
            }
        }

        if (eliminado) {
            guardarEmpleados(empleados);
            System.out.println("Empleado eliminado correctamente.");
        } else {
            System.out.println("No se encontró ningún empleado con ese DNI.");
        }
    }

        // MÉTODOS DE FICHERO BINARIO
    
    private static List<Alumno> leerEmpleados() {
        List<Alumno> empleados = new ArrayList<>();
        File fichero = new File(FICHERO);

        if (!fichero.exists()) {
            return empleados;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichero))) {
            empleados = (List<Alumno>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }

        return empleados;
    }

    private static void guardarEmpleados(List<Alumno> empleados) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHERO))) {
            oos.writeObject(empleados);
        } catch (IOException e) {
            System.out.println("Error al guardar los empleados: " + e.getMessage());
        }
    }
}
