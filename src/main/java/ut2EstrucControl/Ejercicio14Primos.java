package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio14Primos {

	
	public static boolean comprobarPrimo(int num) {
		int contador = 2, resto;
		boolean esPrimo = true;
		double raizNum = Math.sqrt(num);
		while(contador < raizNum && esPrimo) {
			resto = num % contador;
			System.out.println("El resto de dividir " + num + " y " + contador + " es " + resto );
			if(resto == 0 ) {
				esPrimo=false;
			}
			
			contador++;
		}
		
		/*for(int i = 1; i < num; i++) {
			System.out.print(i + " ");
		}
		
		*/
		
		return esPrimo;
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Introduce un número: ");
		num = sc.nextInt();
		boolean bNumPrimo = comprobarPrimo(num);
		
		if(bNumPrimo == true) {
			System.out.println("El número " + num + " sí es primo.");
		}
		else {
			System.out.println("El número " + num + " no es primo.");
		}
		
		sc.close();
	}

}
