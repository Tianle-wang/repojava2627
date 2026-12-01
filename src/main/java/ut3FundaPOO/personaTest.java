package ut3FundaPOO;

public class personaTest {

	public static void main(String[] args) {
		
		Persona persona1 = new Persona("Pepito", 45, 1.80);
		persona1.saludar();
		persona1.cumplirAnyos();
		System.out.println(persona1.toString());
		persona1.crecer(0.35);
		System.out.println(persona1.toString());
		
		
		
	}

}
