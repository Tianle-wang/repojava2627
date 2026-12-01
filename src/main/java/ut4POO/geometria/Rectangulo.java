package ut4POO.geometria;

public class Rectangulo extends Figura{
	private double base;
	private double altura;
	
	public Rectangulo(double paramBase, double paramAltura) {
		super();
		this.base = paramBase;
		this.altura = paramAltura;
	}
	
	public void calcularArea(){
		total = base * altura;
	}
	
}
