package ut1IntroProg.refuerzo;
import java.util.InputMismatchException;
import java.util.Scanner;

public class simulacro2026 {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		try {
			int km, cal = 0, total = 0;
			do{
				System.out.print("Introduce los km: ");
				km = sc.nextInt();
				if(km!=0){
					cal = cal+km*2;
					System.out.println(cal);
					
					total = total + cal;
					System.out.println(total);
				}
				
			}while(km!=0);
			
			System.out.println(total + "km");
			
			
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
