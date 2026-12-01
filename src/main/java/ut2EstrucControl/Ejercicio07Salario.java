package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio07Salario {
	/* Programa que calcula el salario neto semanal de  un trabajador.
	 * en función de las horas trabajadas y sus impuestos.
	 * - Las primeras 35 horas tarifa normal
	 * - Más de 35 horas a 1.5 la tarifa normal
	 * Impuestos:
	 * - Los primeros 500 euros libres de impuestos
	 * - Los siguientes 400 25% impuestos.
	 * - Los restantes un 45% de impuestos.
	 * - Pide por pantalla :
	 * - 1: Horas trabajadas esta semana
	 * - 2: Precio hora tarifa normal
	 * - Muestra por pantalla 
	 * - salario bruto, impuestos, salario neto(salario - impuestos)
	 *
	 */
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double salario, salarioDes1, salarioDes2, bruto, neto, impuestos, horas, tarifa, horasDes;
		
		System.out.print("Introduce tu las horas que trabajas: ");
		horas = sc.nextDouble();
		
		System.out.print("Introduce tu precio de tarifa por hora:");
		tarifa = sc.nextDouble();
		
		if (horas > 35) {
			horasDes = horas - 35;
			horas = 35;
		}else {
			horasDes = 0;
		}
		
		salario = ((horasDes*1.5)+horas) * tarifa;
		
		bruto = salario;
		
		if(salario > 900) {
			salarioDes1 = (salario - 900) * 0.55;
			salarioDes2 = (900 - 500) *0.75;
			salario = 500;
		}else if (salario > 500){
			salarioDes1 = 0;
			salarioDes2 = (salario - 500) * 0.75;
			salario = 500;
		}else {
			salarioDes1 = 0;
			salarioDes2 = 0;
		}
		
		neto = salario + salarioDes1 + salarioDes2;
		
		impuestos = bruto - neto;
		
		System.out.println("El salario bruto; " + bruto);
		System.out.println("Los impuestos han sido de: " + impuestos);
		System.out.println("El salario neto:" + neto);
		
		
		sc.close();
	}

}
