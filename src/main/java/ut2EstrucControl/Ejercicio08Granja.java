package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio08Granja {
	
	/* 1- Kilos de comida 
	 * 2- Animales tengo
	 * 3- Kilos de comida por animal
	 */
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double kilos, animales, cantidad;
		
		System.out.print("Introduce los kilos de comida: ");
		kilos = sc.nextDouble();
		
		System.out.print("Introduce la cantidad de animales: ");
		animales = sc.nextDouble();
		
		System.out.print("Introduce los kilos que se come cada animal: ");
		cantidad = sc.nextDouble();
		
		if(kilos/animales < cantidad) {
			System.out.println("No hay suficiente comida porque necesitamos " + cantidad*animales + " kg");
		}else {
			System.out.println("Hay suficiente comida porque hay " + kilos + " kg y necesitamos " + cantidad*animales + " kg");
		}
		System.out.println("La ración por animal es: " + kilos/animales + " kg");
		
		
		sc.close();
	}

}
