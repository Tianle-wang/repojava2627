package ut1IntroProg.refuerzo;

import java.util.Scanner;

public class Ejercicio2DescuentoTianle {

	/*
	 * Una tienda quiere premiar a sus clientes con un descuento especial. Escribe
	 * un programa en Java que solicite al usuario el importe total de una compra.
	 * Si el importe es superior a 100 €, se aplicará un descuento de 10 €. En caso
	 * contrario, el precio permanecerá sin cambios. El programa deberá mostrar el
	 * precio final que debe pagar el cliente. Importante: El cálculo del precio
	 * final debe realizarse utilizando el operador ternario (? :).
	 */

	/**
	 * Calcula el precio final aplicando un descuento de 10 € si el importe supera
	 * los 100 €.
	 *
	 * @param importe Importe de la compra
	 * @return Precio final
	 */
	public static double calcularPrecioFinal(double importe) {
		double precioFinal;
		precioFinal = importe>100 ? importe-10 : importe;
		return precioFinal;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double importe, precioFinal;
		
		System.out.print("Introduce el importe total de compra: ");
		importe = sc.nextDouble();
		
		precioFinal = calcularPrecioFinal(importe);
		System.out.println("El precio final es: " + precioFinal + "€");
		
		sc.close();
		
	}

}
