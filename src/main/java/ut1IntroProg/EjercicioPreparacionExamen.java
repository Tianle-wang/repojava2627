package ut1IntroProg;

import java.util.Scanner;

public class EjercicioPreparacionExamen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int num, camp;
		String comprobacion;
		
		System.out.print("Escribe el número de metros: ");
		num = sc.nextInt();
		
		
		System.out.print("Escribe cuántos campos de fútbol son: ");
		camp = sc.nextInt();
		

		
		comprobacion = camp*4050 <= num && num <= camp*10800 ? "Verdadero": "Falso";
		
		System.out.println(comprobacion);
		
		sc.close();
	}

}
