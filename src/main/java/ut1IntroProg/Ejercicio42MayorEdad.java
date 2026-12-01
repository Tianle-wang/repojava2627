package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio42MayorEdad {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int añoActual, añoNacimiento, edad;
		String mayorMenor;
		System.out.print("Introduce tu año de nacimiento: ");
		añoNacimiento = sc.nextInt();
		System.out.print("Introduce el año actual: ");
		añoActual = sc.nextInt();
		
		edad = añoActual - añoNacimiento;
		
		mayorMenor = edad >= 18 ? "mayor": "menor";
		
		System.out.println("Eres " + mayorMenor + " de edad.");
		sc.close();
	}

}
