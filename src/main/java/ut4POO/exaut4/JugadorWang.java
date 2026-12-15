package ut4POO.exaut4;

public class JugadorWang extends IntegranteSeleccionWang{
	private int dorsal;
	private String demarcacion;
	
	
	
	public JugadorWang(int id, String nombre, String apellidos, int edad, int dorsal, String demarcacion) {
		super(id, nombre, apellidos, edad);
		this.dorsal = dorsal;
		this.demarcacion = demarcacion;
	}

	public void jugarPartido() {
		System.out.println("Juega partido");
	}
	
	public void entrenar() {
		System.out.println("Entrena");
	}
	
	public void viajar() {
		System.out.println("Viaja");
	}

	@Override
	public String toString() {
		return "JugadorWang [dorsal=" + dorsal + ", demarcacion=" + demarcacion + "]";
	}
	
	
	

}
