package ut4POO.costesflota;

public abstract class Vehiculo {
	private String matricula;
	private double autonomiaKm;
	private boolean enRuta;
	
	public Vehiculo(String matricula, double autonomiaKm, boolean enRuta) {
		//matricula: no nula ni vacía (IllegalArgumentException si no cumple).
		if(matricula == null || matricula.isBlank()) {
			throw new IllegalArgumentException("La matricula no puede ser nula o vacía. ");
		}
		//autonomiaKm: mayor que 0 (IllegalArgumentException si es menor o igual que 0).
		if(autonomiaKm <=0){
			throw new IllegalArgumentException("La autonomia tiene que ser mayor que 0. ");
		}
		
		this.matricula = matricula;
		this.autonomiaKm = autonomiaKm;
		this.enRuta = enRuta;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public double getAutonomiaKm() {
		return autonomiaKm;
	}

	public void setAutonomiaKm(double autonomiaKm) {
		this.autonomiaKm = autonomiaKm;
	}

	public boolean isEnRuta() {
		return enRuta;
	}

	public void setEnRuta(boolean enRuta) {
		this.enRuta = enRuta;
	}
	
	public abstract double calcularCosteRuta(double km, double precioUnidad);
		
}
