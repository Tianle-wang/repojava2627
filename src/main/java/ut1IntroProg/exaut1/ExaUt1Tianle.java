package ut1IntroProg.exaut1;

import java.util.Scanner;

public class ExaUt1Tianle {


 // Constantes con los precios de las entradas


 public static final double PRECIO_INFANTIL = 5.5;


 public static final double PRECIO_JUVENIL = 8.2;


 public static final double PRECIO_ADULTO = 12.5;


 public static final double PRECIO_SENIOR = 6.0;


 


 /**


 * Calcula el importe total de las entradas.


 *


 * @param infantiles número de entradas infantiles


 * @param juveniles número de entradas juveniles


 * @param adultos número de entradas de adulto


 * @param seniors número de entradas senior


 * @return importe total a pagar


 */


 public static double calcularImporte(int infantiles, int juveniles, int adultos, int seniors) {
	 double importe;
	 importe = ((infantiles * PRECIO_INFANTIL) + (juveniles * PRECIO_JUVENIL) + (adultos * PRECIO_ADULTO) + (seniors * PRECIO_SENIOR));
	 return importe;


 }


 


 public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 int infantiles, juveniles, adultos, seniors;
	 double importe;
	 
	 System.out.print("¿Cuántas entradas infantiles?: ");
	 infantiles = sc.nextInt();
	 System.out.print("¿Cuántas entradas juveniles?: ");
	 juveniles = sc.nextInt();
	 System.out.print("¿Cuántas entradas adulto?: ");
	 adultos = sc.nextInt();
	 System.out.print("¿Cuántas entradas senior?: ");
	 seniors = sc.nextInt();
	 
	 importe = calcularImporte(infantiles, juveniles, adultos, seniors);
	 
	 System.out.println("***El precio total es: " + importe);
	 
	 sc.close();
	 
	 

 }


 


 


}