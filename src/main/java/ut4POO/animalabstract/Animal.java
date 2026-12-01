package ut4POO.animalabstract;

abstract class Animal {
	
	//Método abstracto
	public abstract void hacerSonido();
	
	//Método concreto
	public void moverse() {
		System.out.println("El animal se está moviendo");	
	}
}//fin de la clase animal

//Defino ahora una clase perro
class Perro extends Animal{
	@Override
	public void hacerSonido() {
		System.out.println("¡Guau Guau!");	
	}
}


class Vaca extends Animal {
	@Override
	public void hacerSonido() {
		System.out.println("¡Muuu!");
		
	}
}

