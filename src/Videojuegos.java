
public class Videojuegos {
	private String nombre;
	private String genero;
	private String plataforma;
	private double precio;
	
	
	public Videojuegos(String nombre, String genero, String plataforma, double precio) {
		this.nombre = nombre;
		this.genero = genero;
		this.plataforma = plataforma;
		this.precio = precio;
	}


	@Override
	public String toString() {
		return "Videojuegos [nombre=" + nombre + ", genero=" + genero + ", plataforma=" + plataforma + ", precio="
				+ precio + "]";
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getGenero() {
		return genero;
	}


	public void setGenero(String genero) {
		this.genero = genero;
	}


	public String getPlataforma() {
		return plataforma;
	}


	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	

}
