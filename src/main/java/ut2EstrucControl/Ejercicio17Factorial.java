package ut2EstrucControl;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Ejercicio17Factorial {
	
	
	public static int factorial(int num) {
		if(num == 0) {
			num = 1;
		}else {
			for(int i = num; i > 1; i--) {
				num = num * (i-1);
			}
		}
		return num;
	}
	
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
		int num, factorial;
		System.out.print("Introduce un número para calcular su factorial: ");
		num = sc.nextInt();
		
		factorial = factorial(num);
		System.out.println(factorial);
		}
		
		
		
		catch(InputMismatchException ime) {
			System.err.println("Error al leer el número, debe ser un número entero.");
			//ime.printStackTrace();
		}catch(ArithmeticException ae){
			System.err.println("Error al leer el número, debe ser un número distinto a cero.");
			//ae.printStackTrace();
		}catch(Exception ex) {
			System.err.println("Error general:");
			ex.printStackTrace();
		}
		
		finally {
			//Se ejecuta simpre falle o no falle el programa
			sc.close();
		}
	}

}
