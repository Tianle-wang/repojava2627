package ut3FundaPOO.simula;

public class Cliente {
	private String nombre;
	private String email;

	private Videojuego videojuego;

	public Cliente(String nombre, String email) {
		super();
		this.nombre = nombre;
		this.email = email;
	}
	
	public void comprarVideojuego(Videojuego videojuego) {
		this.videojuego = videojuego;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Videojuego getVideojuego() {
		return videojuego;
	}

	public void setVideojuego(Videojuego videojuego) {
		this.videojuego = videojuego;
	}

	@Override
	public String toString() {
		return "Cliente [nombre=" + nombre + ", email=" + email + ", videojuego=" + videojuego + "]";
	}
	
	
}
