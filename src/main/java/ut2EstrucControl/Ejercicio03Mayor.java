package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio03Mayor {

	public static void main(String[] args) {
		// Escribe un programa que pida dos números y muestre el mayor
		//Hay que usar un else if
		Scanner sc = new Scanner(System.in);
		int num1, num2;
		
		System.out.print("Introduce el primer número: ");
		num1 = sc.nextInt();
		System.out.print("Introduce el segundo número: ");
		num2 = sc.nextInt();
		
		if(num1 > num2) {
			System.out.println(num1 + " es mayor.");
		}else if(num1 < num2){
			System.out.println(num2 + " es mayor.");
		}else {
			System.out.println(num1 + " y " + num2 + " son iguales.");
		}
		
		sc.close();
	}

}
