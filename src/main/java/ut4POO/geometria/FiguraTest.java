package ut4POO.geometria;

public class FiguraTest {

	public static void main(String[] args) {
		Rectangulo rectangulo1 = new Rectangulo(25,50);
		Triangulo triangulo1 = new Triangulo(25, 50);
		Circulo circulo1 = new Circulo(36);
		rectangulo1.calcularArea();
		triangulo1.calcularArea();
		circulo1.calcularArea();
		rectangulo1.mostrarArea();
		triangulo1.mostrarArea();
		circulo1.mostrarArea();
	}

}
