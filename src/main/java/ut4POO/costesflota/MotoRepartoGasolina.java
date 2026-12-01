package ut4POO.costesflota;

public class MotoRepartoGasolina extends Vehiculo{
	
	private double litrosPor100Km;
	public MotoRepartoGasolina(String matricula, double autonomiaKm, boolean enRuta, double litrosPor100Km) {
		super(matricula, autonomiaKm, enRuta);
		this.litrosPor100Km = litrosPor100Km;
	}
	@Override
	public double calcularCosteRuta(double km, double precioUnidad) {
		double coste = (km/100)*litrosPor100Km*precioUnidad;
		return coste;
	}
	@Override
	public String toString() {
		return "MotoRepartoGasolina [litrosPor100Km=" + litrosPor100Km + ", getMatricula()=" + getMatricula()
				+ ", getAutonomiaKm()=" + getAutonomiaKm() + ", isEnRuta()=" + isEnRuta() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}
