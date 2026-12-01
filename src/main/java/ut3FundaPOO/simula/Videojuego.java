package ut3FundaPOO.simula;

public class Videojuego {
	
	private String titulo;
	private String plataforma;
	private double precio;

	private static int totalVideojuegos;

	public Videojuego(String titulo, String plataforma, double precio) {
		super();
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.precio = precio;
		totalVideojuegos++;
	}
	
	public static int getTotalVideojuegos() {
		return totalVideojuegos;
	}
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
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

	public static void setTotalVideojuegos(int totalVideojuegos) {
		Videojuego.totalVideojuegos = totalVideojuegos;
	}

	@Override
	public String toString() {
		return "Videojuego [titulo=" + titulo + ", plataforma=" + plataforma + ", precio=" + precio + "]";
	}
	
	
	
}
