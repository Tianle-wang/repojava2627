package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio2Entrada {

	public static void main(String[] args) {
		// Pedir dos número y mostrar por pantala la suma resta multiplicación y división.
		System.out.print("Escribe el primer número:");
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		System.out.print("Escribe el segundo número: ");
		Scanner src = new Scanner(System.in);
		int num2 = sc.nextInt();
		
		System.out.println("La suma es: " + (num1 + num2) );
		System.out.println("La resta es: " + (num1 - num2) );
		System.out.println("La multiplicación es: " + (num1 * num2) );
		System.out.println("La división es: " + (num1 / num2) );
		
		sc.close();
	}

}
