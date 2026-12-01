package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio05Notas {

	public static void main(String[] args) {
		// Pide un número
		//Valida éste entre 0 y 10
		//De 0 a 3 Muy deficiente, de 3 a 5 Insuficiente, de 5 a 6 bien, de 6 a 9 Notable, de 9 a 10 sobresaliente
		Scanner sc = new Scanner(System.in);
		double num;
		
		System.out.print("Introduzca la nota: ");
		num = sc.nextDouble();
		
		if(num >= 0.0 && num < 3.0 ) { 
			System.out.println("Muy deficiente.");
		}else if(num >= 3.0 && num < 5.0 ) { 
			System.out.println("Insuficiente.");
		}else if(num >= 5.0 && num < 6.0 ) { 
			System.out.println("Bien.");
		}else if(num >= 6.0 && num < 9.0 ) { 
			System.out.println("Notable.");
		}else if(num >= 9.0 && num <= 10.0 ) { 
			System.out.println("Sobresaliente.");
		}else {
			System.out.println("Nota no válida, debe estar entre 0 y 10.");
		}
		
		sc.close();
		
		
		
	}

}
