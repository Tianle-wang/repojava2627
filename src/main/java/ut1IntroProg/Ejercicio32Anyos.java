package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio32Anyos{

	
	public static int calcularEdadActual(int paramAnyoNacimiento, int paramAnyoActual) {
		return paramAnyoActual - paramAnyoNacimiento;
	}
	public static void main(String[] args) {
		
		System.out.print("Dime el anyo en el que estamos: ");
		Scanner sc1 = new Scanner(System.in);
		int anyoActual = sc1.nextInt();
		System.out.print("Ahora dime el anyo en el que has nacido: ");
		Scanner sc2 = new Scanner(System.in);
		int anyoNacido = sc2.nextInt();
		System.out.println("Tienes " + (anyoActual - anyoNacido) + " anyos.");
		sc1.close();
		sc2.close();

	}

}
