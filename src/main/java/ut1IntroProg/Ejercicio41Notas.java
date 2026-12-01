package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio41Notas {
	
	public static double calcularExpAca(int numTotal) {
		return numTotal/3;
	}
	
	public static int calcularBolCal(int numTotal) {
		return numTotal/3;
	}
	
	
	public static void main(String[] args) {
		System.out.print("Nota primer trimestre: ");
		Scanner sc1 = new Scanner(System.in);
		int num1 = sc1.nextInt();
		
		System.out.print("Nota segundo trimestre: ");
		Scanner sc2 = new Scanner(System.in);
		int num2 = sc2.nextInt();
		
		System.out.print("Nota tercer trimestre: ");
		Scanner sc3 = new Scanner(System.in);
		int num3 = sc3.nextInt();
		
		int numTotal = (num1 + num2 + num3);
		double expAca = calcularExpAca(numTotal);
		int bolCal = (num1 + num2 + num3)/3;
		
		
		System.out.println("Boletin de calificaciones: " + bolCal);
		System.out.println("Expediente académico: " + expAca);


	}

}
