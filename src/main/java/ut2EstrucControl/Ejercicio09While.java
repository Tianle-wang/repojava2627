package ut2EstrucControl;

public class Ejercicio09While {
	public static void main(String[] args) {
        int i = 1;
        System.out.print("Número:");
        while (i <= 10) {
        	System.out.print(" " + i);
            i++;
        }
        
        System.out.print("\nCuenta regresiva:");
        int contador = 10;
        while (contador >= 1) {
        	System.out.print(" " + contador );
        	contador--;
        }
        System.out.println("");
        
        System.out.print("Números pares: ");
        int num = 0;
        while (num <= 100 && num >=0) {
            if (esPar(num)) {
                System.out.print(num + " ");
            }
            num++;
        }
        System.out.println("");
       
        
        System.out.println();
        String sCad = "Hola ";
        contador =1;
        while(contador <= 5) {
        	System.out.println(sCad);
        	sCad += contador++;
        	
        }
        
        
        
        
        
        //Fin
	}
			
	private static boolean esPar(int iNum) {
		return(iNum % 2 == 0 );
	
	}
	
	
	
}


