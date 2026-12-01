package ut4POO.geometria;

public class Circulo extends Figura {
	public double PI = 3.14;
	public double radio;
	public Circulo( double paramRadio) {
		super();
		this.radio = paramRadio;
	}
	
	public void calcularArea() {
		total = PI * radio*radio;
	}
}
