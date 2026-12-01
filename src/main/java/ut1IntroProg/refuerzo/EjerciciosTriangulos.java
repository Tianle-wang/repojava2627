package ut1IntroProg.refuerzo;
import java.util.Scanner;

public class EjerciciosTriangulos {

	public static void main(String[] args) {
		// Punta Izquierda arriba derecha
		Scanner sc = new Scanner(System.in);
		int n;
		
		n = sc.nextInt();
		
		for (int i = 1; i <= n; i++) {
		    for (int j = 1; j <= i; j++) {
		        System.out.print("*");
		    }
		    System.out.println();
		}
		System.out.println();
		
		//Punta Izquierda abajo derecha
		
		for (int i = n; i >= 1; i--) {
		    for (int j = 1; j <= i; j++) {
		        System.out.print("*");
		    }
		    System.out.println();
		}
		System.out.println();
		
		//Punta Derecha arriba izquierda
		
		for (int i = 1; i <= n; i++) {
		    for (int j = 1; j <= n - i; j++) {
		        System.out.print(" ");
		    }
		    for (int k = 1; k <= i; k++) {
		        System.out.print("*");
		    }
		    System.out.println();
		}
		System.out.println();
		
		//Punta Derecha abajo izquierda
		
		for (int i = n; i >= 1; i--) {
		    for (int j = 1; j <= n - i; j++) {
		        System.out.print(" ");
		    }
		    for (int k = 1; k <= i; k++) {
		        System.out.print("*");
		    }
		    System.out.println();
		}
		System.out.println();
		
		//Punta Medio arriba 
		
				for (int i = 1; i <= n; i++) {
				    for (int j = 1; j <= n - i; j++) {
				        System.out.print(" ");
				    }
				    for (int k = 1; k <= (2 * i - 1); k++) {
				        System.out.print("*");
				    }
				    System.out.println();
				}
				System.out.println();
		
		//Punta medio abajo

		for (int i = n; i >= 1; i--) {
		    for (int j = 1; j <= n - i; j++) {
		        System.out.print(" ");
		    }
		    for (int k = 1; k <= (2 * i - 1); k++) {
		        System.out.print("*");
		    }
		    System.out.println();
		}
		System.out.println();
		
		//Rombo
		
		for (int i = 1; i <= n; i++) {
		    for (int j = 1; j <= n - i; j++) System.out.print(" ");
		    for (int k = 1; k <= (2 * i - 1); k++) System.out.print("*");
		    System.out.println();
		}
		for (int i = n - 1; i >= 1; i--) {
		    for (int j = 1; j <= n - i; j++) System.out.print(" ");
		    for (int k = 1; k <= (2 * i - 1); k++) System.out.print("*");
		    System.out.println();
		}
		

	}

}
