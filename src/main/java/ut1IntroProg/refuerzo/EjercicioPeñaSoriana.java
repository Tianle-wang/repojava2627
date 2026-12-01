package ut1IntroProg.refuerzo;
import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioPeñaSoriana {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			int media, num, mejor = 0, peor = 0, sum = 0;
			String respuesta = "", dia = "", noche = "";
			
			System.out.println("Introduce la recaudación de Martes a Domingo: ");
			
			for(int i=2; i<=7; i++) {
				
				switch(i) {
				case 2->
					System.out.print("Recaudación del Martes: ");
				case 3->
					System.out.print("Recaudación del Miercoles: ");
				case 4->
					System.out.print("Recaudación del Jueves: ");
				case 5->
					System.out.print("Recaudación del Viernes: ");
				case 6->
					System.out.print("Recaudación del Sábado: ");
				case 7->
					System.out.print("Recaudación del Domingo: ");
				default->
					System.out.print("");
				}	
				num = sc.nextInt();
				
				if(i <= 7) {
					sum = sum + num;
				}
				media = sum/6;
				
				
				if(num > mejor && i == 2) {
					mejor=num;
					dia="Martes";
				}else if(num > mejor && i == 3) {
					mejor=num;
					dia="Miercoles";
				}else if(num > mejor && i == 4) {
					mejor=num;
					dia="Jueves";
				}else if(num > mejor && i == 5) {
					mejor=num;
					dia="Viernes";
				}else if(num > mejor && i == 6) {
					mejor=num;
					dia="Sábado";
				}else if(num > mejor && i == 7) {
					mejor=num;
					dia="Domingo";
				}
				
				if(num > peor && i == 2) {
					peor=num;
					noche="Martes";
				}else if(num < peor && i == 3) {
					peor=num;
					noche="Miercoles";
				}else if(num < peor && i == 4) {
					peor=num;
					noche="Jueves";
				}else if(num < peor && i == 5) {
					peor=num;
					noche="Viernes";
				}else if(num < peor && i == 6) {
					peor=num;
					noche="Sábado";
				}else if(num < peor && i == 7) {
					peor=num;
					noche="Domingo";
				}
				
				if(media < num) {
					respuesta = "SI";
				}else {
					respuesta = "NO";
				}
				
				
			}
			System.out.println("Mejor día: " + dia);
			System.out.println("Peor día: " + noche);
			System.out.println(respuesta);
			
			
			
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
