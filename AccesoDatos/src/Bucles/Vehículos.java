package Bucles;

/*Crea la clase vehículos con los atributos: matricula, marca y precio de compra. Como
métodos tendremos los constructores, los getters y setters, el toString y un método
propios llamado pvp que recibe por parámetros un beneficio que será un número entero
entre 0 y 100 y devuelve el precio de venta al público. Para calcularlo se utiliza la siguiente
fórmula: pvp= preciocompra+((preciocompra*beneficio)/100)*/

public class Vehículos {
	
	protected String matricula;
	protected String marca;
	protected int precio_compra;
	

	public Vehículos(String matricula, String marca, int precio_compra) {
		super();
		this.matricula = matricula;
		this.marca = marca;
		this.precio_compra = precio_compra;
	}


	public String getMatricula() {
		return matricula;
	}


	public Vehículos() {
		super();
	}


	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public int getPrecio_compra() {
		return precio_compra;
	}


	public void setPrecio_compra(int precio_compra) {
		this.precio_compra = precio_compra;
	}


	@Override
	public String toString() {
		return "Vehículos [matricula=" + matricula + ", marca=" + marca + ", precio_compra=" + precio_compra + "]";
	}

	public double pvp(int beneficio) {
		
		return precio_compra+((precio_compra*beneficio)/100);
		
	}

}
