package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio40TiposConver {
	
	public static void main(String[] args) {
		
		//tipos básicos
		byte byEdad = 30;
		double dAltura = 1.75;//ocupa 64 bits
		char cInicial = 'A';
		boolean bEstudiante = true; 
		int iNum = 3; //ocupa 32 bits
		
		System.out.println("Edad: " + byEdad);
		System.out.println("Altura: " + dAltura);
		System.out.println("Inicial: " + cInicial);
		System.out.println("Estudiante: " + bEstudiante);
		System.out.println("iNum: " + iNum);
		
		double dNum = iNum; 
		System.out.println("dNum: " + dNum);
		
		//si dnum vale 3.0 cuanto vale iNum2??
		//int iNum2 = dNum; -> error
		
		//lo que puedo hacer es cortarlo (quedarme con la parte entera)
		int iNum2 = (int) dNum;
		System.out.println("iNum2: " + iNum2);
		
		
		
		
		
		
		
		
	}

}
