package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio02Iguales {

	public static void main(String[] args) {
		// Escribe un programa que pida dos números y que muestre si son iguales
		Scanner sc = new Scanner(System.in);
		int num1, num2;
		
		System.out.print("Introduce el primer número: ");
		num1 = sc.nextInt();
		System.out.print("Introduce el segundo número: ");
		num2 = sc.nextInt();
		
		if(num1 == num2) {
			System.out.println(num1 + " y " + num2 + " son números iguales.");
		}else{
			System.out.println(num1 + " y " + num2 + " son números diferentes.");
		}
		
		sc.close();
	}

}
