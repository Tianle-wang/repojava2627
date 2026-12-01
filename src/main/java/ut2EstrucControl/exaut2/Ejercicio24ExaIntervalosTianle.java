package ut2EstrucControl.exaut2;
 
import java.util.InputMismatchException;
import java.util.Scanner;
 
public class Ejercicio24ExaIntervalosTianle {
 
/**
* Método suma
* @param int inferior
* @param int superior
* @return int 
* @author JAGD
*/
public static int suma(int inferior, int superior) {
	int suma = 0;
	for(int i = inferior; i <= superior; i++) {
		suma = suma + i;
	}
	return suma;
}
 
/**
* Método media
* @param int inferior
* @param int superior
* @return double 
* @author JAGD
*/
public static double media(int inferior, int superior) {
	double media = 0,contador = 0, suma = 0;
	
	for(int i = inferior; i<= superior; i++) {
		suma = suma + i;
		contador++;
	}
	media = suma/contador;
	
	return media;
}
 
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int inferior, superior, opcion, suma;
	double media;
	
	try {
		System.out.println("Menú del programa del alumno Tianle");
		System.out.print("Introduce el límite inferior: ");
		inferior = sc.nextInt();
		System.out.print("Introduce el límite superior: ");
		superior = sc.nextInt();
		
		do {
			System.out.println();
			System.out.println("--- Menú ---");
			System.out.println("1.Calcular suma intervalo \n2.Calcular media intervalo \n0.Salir");
			opcion = sc.nextInt();
			
			switch(opcion){
			case 1:
				suma = suma(inferior, superior);
				System.out.println("La suma del intervalo es de: " + suma);
				break;
			case 2:
				media = media(inferior, superior);
				System.out.println("La media del intervalo es de: " + media);
				break;
			default:
				System.out.println("Introduce otro número.");
			}
			
		}while(opcion != 0);
		System.out.println("Fin del programa.");
	}
	
	
	
	catch(InputMismatchException ime) {
		System.out.println("Error: debes introducir un número entero.");
		//ime.printStackTrace();
	}
	catch(Exception ex) {
		System.err.println("Error general:");
		//ex.printStackTrace();
	}
	finally {
		sc.close();
		System.out.println("Cerrando recursos...");
	}
}

}