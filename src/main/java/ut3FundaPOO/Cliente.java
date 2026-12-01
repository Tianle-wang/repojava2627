package ut3FundaPOO;

public class Cliente {
	private String nombre;
	private String direccion;
	private Perro perro;
	
	public Cliente(String nombre, String direccion) {
		super();
		this.nombre = nombre;
		this.direccion = direccion;
	}
	
	public void comprarPerro(Perro Perro) {
		perro = Perro;
	}
	
	
	@Override
	public String toString() {
		return "Cliente [nombre=" + nombre + ", direccion=" + direccion + ", perro=" + perro + "]";
	}
	
	
	
	
}
