package ut4POO.exaut4;

public class EntrenadorWang extends IntegranteSeleccionWang{
	private String idFederacion;
	
	
	
	public EntrenadorWang(int id, String nombre, String apellidos, int edad, String idFederacion) {
		super(id, nombre, apellidos, edad);
		this.idFederacion = idFederacion;
	}

	public void dirigirPartido() {
		System.out.println("Dirige partido");
	}
	
	public void dirigirEntrenamient() {
		System.out.println("Dirige entrenamiento");
	}

	@Override
	public String toString() {
		return "EntrenadorWang [idFederacion=" + idFederacion + "]";
	}
	
	

}
