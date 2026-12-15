package ut5POOAvanzada.interfazmult;

public class Gato implements NoiseMaker, FoodEater{

	@Override
	public void eat(String comida) {
		System.out.println(comida);
	}

	@Override
	public String makeNoise() {
		return "miau que hambre";
	}
	
}
