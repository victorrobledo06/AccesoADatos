package Colecciones;

	import java.io.IOException;
	import java.io.RandomAccessFile;

	public class Ejercicio32 {

	    // Cada registro tendrá un tamaño fijo:
	    // int (4 bytes) + nombre (20 chars = 40 bytes) + double (8 bytes) + int (4 bytes) = 56 bytes
	    // Usaremos este tamaño para posicionarnos correctamente en el archivo
	    static final int TAM_NOMBRE = 20; 
	    static final int TAM_REGISTRO = 4 + (2 * TAM_NOMBRE) + 8 + 4;

	    public static void main(String[] args) {
	        String archivo = "productos.dat";

	        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {

	            // --- 1. Escribir los 3 productos ---
	            escribirProducto(raf, 1, "Leche", 1.50, 100);
	            escribirProducto(raf, 2, "Pan", 8.75, 200);
	            escribirProducto(raf, 3, "Zumo", 15.30, 50);

	            // --- 2. Leer el producto 2 ---
	            int numeroProducto = 2;
	            leerProducto(raf, numeroProducto);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    // Método para escribir un producto en el archivo
	    static void escribirProducto(RandomAccessFile raf, int codigo, String nombre, double precio, int cantidad) throws IOException {
	        // Mover el puntero al lugar donde va el producto (registro fijo)
	        long posicion = (codigo - 1) * TAM_REGISTRO;
	        raf.seek(posicion);

	        raf.writeInt(codigo);

	        // Rellenar el nombre con espacios hasta los 20 caracteres
	        if (nombre.length() > TAM_NOMBRE)
	            nombre = nombre.substring(0, TAM_NOMBRE);
	        StringBuilder sb = new StringBuilder(nombre);
	        while (sb.length() < TAM_NOMBRE)
	            sb.append(' ');
	        raf.writeChars(sb.toString());

	        raf.writeDouble(precio);
	        raf.writeInt(cantidad);
	    }

	    // Método para leer un producto
	    static void leerProducto(RandomAccessFile raf, int codigo) throws IOException {
	        long posicion = (codigo - 1) * TAM_REGISTRO;
	        raf.seek(posicion);

	        int cod = raf.readInt();

	        char[] nombreChars = new char[TAM_NOMBRE];
	        for (int i = 0; i < TAM_NOMBRE; i++) {
	            nombreChars[i] = raf.readChar();
	        }
	        String nombre = new String(nombreChars).trim();

	        double precio = raf.readDouble();
	        int cantidad = raf.readInt();

	        System.out.println("Producto: " + cod);
	        System.out.println("Nombre: " + nombre);
	        System.out.println("Precio: " + precio);
	        System.out.println("Cantidad en stock: " + cantidad);
	    }
	}
