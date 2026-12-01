package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio09DoWhile {

	public static void main(String[] args) {
        //Programa que pide un pnúmero por consola hast que introduzca un 0
		//Cuando termina muestra el mayor
		
		Scanner sc = new Scanner(System.in);
		int num, mayor = Integer.MIN_VALUE;
        
        do {
            System.out.print("Introduce número: ");
            num = sc.nextInt();
            if(num>mayor) {
            	mayor = num;
            }
        } while (num != 0); 
        System.out.println("El mayor es: " + mayor);
        
        
        
        
        
        sc.close();
        //Fin
    }

	
}
