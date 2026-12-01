package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio04Ordenar {

	public static void main(String[] args) {
		//Pide tres números y los muestra oredenados de mayor a menor usando if - else if.
		Scanner sc = new Scanner(System.in);
		int num1, num2, num3;
		
		System.out.print("Introduce el primer número: ");
		num1 = sc.nextInt();
		System.out.print("Introduce el segundo número: ");
		num2 = sc.nextInt();
		System.out.print("Introduce el tercer número: ");
		num3 = sc.nextInt();
		
		if(num1 > num2 && num2 > num3) {
			System.out.println(num1 + " " + num2 +  " " + num3 );
		}else if(num3 > num1 && num1 > num2){
			System.out.println(num3 + " " + num1 +  " " + num2);
		}else if(num2 > num3 && num3 > num1){
			System.out.println(num2 + " " + num3 +  " " + num1);
		}else if(num1 > num3 && num3 > num2){
			System.out.println(num1 + " " + num3 +  " " + num2);
		}else if(num2 > num1 && num1 > num3){
			System.out.println(num2 + " " + num1 +  " " + num3);
		}else if(num3 > num2 && num2 > num1){
			System.out.println(num3 + " " + num2 +  " " + num1);
		}else {
			System.out.println("Hay numeros iguales.");
		}
		
		
		sc.close();
	}

}
