package ut4POO.geometria;

public class Triangulo extends Figura {
	private double dBase;
	private double dAltura;
	
	public Triangulo(double paramBase, double paramAltura) {
		super();
		this.dBase = paramBase;
		this.dAltura = paramAltura;
	}
	
	public void calcularArea() {
		total = (dBase * dAltura)/2;
	}
	
}
