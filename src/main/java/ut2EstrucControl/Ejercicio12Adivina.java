 package ut2EstrucControl;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio12Adivina {

	public static void main(String[] args) {
		//Juego de la adivinaria. Generamos un número aleatorio entre 1 y 100
		//Pide número por consola y debe ejecutar un bucle hasta que se adivine 
		//Pista: siempre dice si el número es mayor o menor que el introducido.
		//1-número aleatorio
		Random random = new Random();
		final int NUMERO_SECRETO = random.nextInt(100) + 1;
		
		//2- bucle hasta que adivina el número
		//3- pedir número al usuario
		//Hacer comprobaciones y si no he acertado decir si > 0 <
		
		Scanner sc = new Scanner(System.in);
		int num;
		
		do{
			System.out.print("Intenta adivinar el número: ");
			num= sc.nextInt();
			
			if(NUMERO_SECRETO> num) {
				System.out.println("El número es mayor.");
			}else if(NUMERO_SECRETO < num) {
				System.out.println("El número es menor.");
			}else {
				System.out.println("Lo has acertado.");
			}
		}while(num != NUMERO_SECRETO ); 
		
		sc.close();
	}

}
