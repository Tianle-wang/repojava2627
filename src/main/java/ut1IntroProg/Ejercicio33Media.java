package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio33Media {
	
	public static double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) / 2.0;
    }
	
	public static void main(String[] args) {
		System.out.print("Dime la nota de la primera asignatura: ");
		Scanner sc1 = new Scanner(System.in);
		float nota1 = sc1.nextFloat();
		System.out.print("Dime la nota de la segunda asignatura: ");
		Scanner sc2 = new Scanner(System.in);
		float nota2 = sc2.nextFloat();
		System.out.println("La media de las dos notas es: " + ((nota1 + nota2)/2));

		sc1.close();
		sc2.close();
	}

}

