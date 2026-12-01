package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio34Circunferencia {
	
	public static double calcularLongitud(double radio) {
		double PI= 3.1416;
		return 2 * PI * radio;
    }

    public static double calcularArea(double radio) {
    	double PI= 3.1416;
    	return PI * radio * radio;
    }
	
	public static void main(String[] args) {
		System.out.print("Dime el radio de una circunferencia: ");
		Scanner sc = new Scanner(System.in);
		double radio = sc.nextDouble();
		double longitud = calcularLongitud(radio);
		double area = calcularArea(radio);
		System.out.println("La longitud de la circunferencia es: " + longitud);
		System.out.println("El área de la circunferencia es de: " + area);
		sc.close();
	}

}
