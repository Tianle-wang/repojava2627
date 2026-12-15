package ut4POO.exaut4;

public class IntegranteSeleccionWang {
	public int id;
	public String nombre;
	public String apellidos;
	public int edad;
	
	
	
	public IntegranteSeleccionWang(int id, String nombre, String apellidos, int edad) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
	}

	public void concentrarse() {
		
	}
	
	public void viajar() {
		
	}
	
	public String getNombreConpleto() {
		return "";
	}

	@Override
	public String toString() {
		return "IntegranteSeleccionWang [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", edad="
				+ edad + "]";
	}
	
	
	
}
