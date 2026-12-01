package ut3FundaPOO.simula;

public class TiendaVideojuegos {
	private String nombre;
	private String direccion;

	private Cliente cliente;

	public TiendaVideojuegos(String nombre, String direccion) {
		super();
		this.nombre = nombre;
		this.direccion = direccion;
	}
	
	public void registrarCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	@Override
	public String toString() {
		return "TiendaVideojuegos [nombre=" + nombre + ", direccion=" + direccion + ", cliente=" + cliente + "]";
	}
	
	
}
