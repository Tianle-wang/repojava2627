package ut5POOAvanzada.interfazanimal;

import ut5POOAvanzada.interfazmult.FoodEater;
import ut5POOAvanzada.interfazmult.Gato;
import ut5POOAvanzada.interfazmult.NoiseMaker;

public class GatoTest {

	public static void main(String[] args) {
		
		System.out.println("Gato1");
		NoiseMaker miRuido = new Gato();
		System.out.println(miRuido.makeNoise());
		
		FoodEater foodEater = new Gato();
		foodEater.eat("Sardinas");
		
		Gato cat = new Gato();
		cat.makeNoise();
		cat.eat("Más sardinas");
		
		
	}

}
