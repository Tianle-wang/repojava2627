package ut3FundaPOO;

public class claseCocheTest {

	public static void main(String[] args) {
		//Voy a crear 1 coche de Juan
		
		ClaseCoche cocheJuan = new ClaseCoche("rojo", 80, 12.8);
		ClaseCoche cocheTianle = new ClaseCoche("blanco", 120, 18.9);
		
		System.out.println("De qué color es el coche? " + cocheJuan.getsColor());
		System.out.println("Y a que velocidad va? " + cocheJuan.getiVelocidad());
		System.out.println("Y tamaño? " + cocheJuan.getdTamanyo());
		
		//Voy a pintar el coche
		cocheJuan.setColor("Negro");
		System.out.println("De qué color es el coche? " + cocheJuan.getsColor());
		
		//Voy a ver todos los atributos
		System.out.println("Ver todods los atributos del coche de una " + cocheJuan.toString());
		
		//acelerar
		cocheJuan.acelerar();
		System.out.println("Y a que velocidad va? " + cocheJuan.getiVelocidad());
		
		cocheJuan.tunear("amarillo", 15.6);
		
		
		
	}

}
