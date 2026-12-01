package ut4POO.geometria;

public class Figura {
	protected double total = 0;
	
	public void mostrarArea(){
		System.out.println("El area de " + this.getClass() + " es: " + total);
	}
	
	public void calcularArea() {
		
	}
	
}
