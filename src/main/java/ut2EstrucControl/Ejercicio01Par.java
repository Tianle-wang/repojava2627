package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio01Par {

	public static void main(String[] args) {
		// uso de if
		//Programa que pide un número al usuario y muestra por pantalla si es par o impar
		Scanner sc = new Scanner(System.in);
		int num;//Número introducido por el usuario
		
		System.out.print("Introduzca el número: ");
		num = sc.nextInt();
		if(num % 2 == 0 ) { //entonces el número es par
			System.out.print("El número " + num + " es par.");
		}else {
			System.out.print("El número " + num + " es impar.");
		}
		
		
		sc.close();
	}

}
