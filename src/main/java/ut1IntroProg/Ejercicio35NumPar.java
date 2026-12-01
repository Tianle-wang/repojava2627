package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio35NumPar {
	
	public static boolean esPar(int num) {
        return (num % 2) == 0;
    }
	
	public static void main(String[] args) {
		System.out.print("Dame un número y te digo si es par o impar: ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		boolean result = esPar(num);
		System.out.println(result);
		
		sc.close();
	}

}
