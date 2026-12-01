package ut2EstrucControl;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Ejercicio16Binario {
	
	
	public static String devolverBinario(int num) {
		
		String binario = "";
		do {
			int resto = num % 2;
			binario = resto + binario;
			num = num / 2;
		}while(num > 0);
		
		return binario;
	}
	
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			int num;
			
			System.out.print("Introduce un número decimal: ");
			num = sc.nextInt();
			String binario = devolverBinario(num);
				
				System.out.println("El número en binario es: " + binario);
		}
		
		
		
		
		
		
		
		
		catch(InputMismatchException ime) {
			System.err.println("Error al leer el número, debe ser un número entero.");
			//ime.printStackTrace();
		}
		catch(Exception ex) {
			System.err.println("Error general:");
			ex.printStackTrace();
		}
		
		finally {
			sc.close();
		}
		
	}

}
