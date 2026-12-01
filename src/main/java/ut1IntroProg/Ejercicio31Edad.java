package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio31Edad {
	
	public static int calcularEdadProximoAnio(int edadActual) {
        return edadActual + 1;
    }
	
	public static void main(String[] args) {
		System.out.print("Dime cual es tu edad: ");
		Scanner sc = new Scanner(System.in);
		int edad = sc.nextInt();
		System.out.println("La edad que tendrás el año que viene es: " +(edad+1));
		sc.close();
	}

}
