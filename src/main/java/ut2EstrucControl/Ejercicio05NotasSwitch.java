package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio05NotasSwitch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int nota;
		System.out.print("¿Qué nota?");
		nota = sc.nextInt();
		
		switch(nota) {
		case 1,2,3,4->
			System.out.println("Insuficiente");
		case 5 ->
			System.out.println("Suficiente");
		case 6->
			System.out.println("Bien");
		case 7,8->
			System.out.println("Notable");
		case 9,10->
			System.out.println("Sobresaliente");
		default->
			System.out.println("Valor no válido");
		}
		sc.close();
	}

}
