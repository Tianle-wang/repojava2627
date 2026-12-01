package ut2EstrucControl;

public class Ejercicio09For {

	public static void main(String[] args) {
        // For sencillo del 1 al 10
        System.out.println("Cuenta ascendente");
		for (int i = 1; i <= 10; i++) {
            System.out.print(" " + i);
        }
		
		System.out.println( "\nCuenta ascendente");
		for (int i = 10; i >= 1; i--) {
            System.out.print(" " + i);
        }
		
		System.out.println( "\nNúmeros Impares");
		for (int i = 1; i <= 20; i+=2) {
            System.out.print(" " + i);
        }
		
		System.out.println("\nSuma de los primeros 100 numeros");
		int y=0;
		for (int i = 0; i <=100; i++) {
			y+=i;
	    }
		System.out.println(y);
		
		/*
		 * Siguiente nivel
		 */
		System.out.print("Matriz3x3");
		for(int x = 1; x <= 3; x++) {
			System.out.println("");
			for(int y1 = 1; y1 <= 3; y1++) {
				System.out.print("(" + x + "," + y1 + ")");
			}
			System.out.println("");
		}
		
		System.out.println("Vamos a pintar un triángulo alineado a la derecha");
		pintarTriangulo();
		
		
	}
		
	private static void pintarTriangulo() {
		
		for (int i = 1; i <= 5; i++) {
            
			for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
	}

}
