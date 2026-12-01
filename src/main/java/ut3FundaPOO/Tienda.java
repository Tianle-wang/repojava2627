package ut3FundaPOO;

public class Tienda {
	private String nombre;
	private String direccion;
	private Cliente cliente;
	
	public Tienda(String nombre, String direccion) {
		super();
		this.nombre = nombre;
		this.direccion = direccion;
	}
	
	public void agregarCliente(Cliente Cliente){
		cliente =Cliente;
	}
	
	@Override
	public String toString() {
		return "Tienda [nombre=" + nombre + ", direccion=" + direccion + ", cliente=" + cliente + "]";
	}
	
	
	
}

	
