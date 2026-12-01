package ut2EstrucControl;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Ejercicio18EstadExamen {
	
	/*
	 * Método para las estadisticas de una clase
	 * con un bucle pide 10 notas por consola y al terminar muestra:
	 * -Números de ceros
	 * -Números de aprobados
	 * -Número de suspensos
	 * -Media de los aprobados
	 * -Media de los negativos
	 * Como siempre control de errores
	 */
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		try {
			int ceros = 0, aprobados = 0, suspensos = 0, pedidos = 1;
			double mediaAprobados, mediaNegativos, totalAprobados = 0, totalNegativos = 0;
			
			while(pedidos <= 10) {
				System.out.print("Introduce la nota " + pedidos + ": ");
				double nota = sc.nextDouble();
				if(nota == 0) {
					ceros++;
				}
				if(nota >= 5) {
					aprobados++;
					totalAprobados = totalAprobados + nota;
				}
				if(nota < 5) {
					suspensos++;
					totalNegativos = totalNegativos + nota;
				}
				
				pedidos++;
			}
			System.out.println("Número de ceros: " + ceros);
			System.out.println("Número de aprobados: " + aprobados);
			System.out.println("Número de suspensos: " + suspensos);
			mediaAprobados = totalAprobados/aprobados;
			mediaNegativos = totalNegativos/suspensos;
			
			if(aprobados == 0){
				System.out.println("No hay aprobados");
			}else {
				System.out.println("La media de aprobados es de: " + mediaAprobados);
			}
				
			if(suspensos == 0) {
				System.out.println("No hay suspensos");
			}else {
				System.out.println("La media de suspensos es de: " + mediaNegativos);
			}
			
			
			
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
