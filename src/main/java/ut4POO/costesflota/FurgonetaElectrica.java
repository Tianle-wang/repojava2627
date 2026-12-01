package ut4POO.costesflota;

public class FurgonetaElectrica extends Vehiculo {
	private double kwhPor100Km;
	
	public FurgonetaElectrica(String matricula, double autonomiaKm, boolean enRuta, double kwhPor100Km) {
		super(matricula, autonomiaKm, enRuta);
		this.kwhPor100Km = kwhPor100Km;
	}

	@Override
	public double calcularCosteRuta(double km, double precioUnidad) {
		if (km <= 0 || precioUnidad <= 0) {
	        throw new IllegalArgumentException("Los km y el precio deben ser mayores que 0");
	    }
		double coste =(km/100)*kwhPor100Km*precioUnidad;
		return coste;
	}

	@Override
	public String toString() {
		return "FurgonetaElectrica [kwhPor100Km=" + kwhPor100Km + ", getMatricula()=" + getMatricula()
				+ ", getAutonomiaKm()=" + getAutonomiaKm() + ", isEnRuta()=" + isEnRuta() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	

}
