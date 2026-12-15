package ut5POOAvanzada.animal;

public abstract class AnimalAbstract {
	//Método abstracto
	public abstract void hacerSonido();
	
	//Método no abstracto
	public void moverse() {
		System.out.println("El animal se está moviendo.");
	}

}
