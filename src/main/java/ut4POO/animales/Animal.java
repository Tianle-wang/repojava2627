package ut4POO.animales;

public class Animal {
	
	private String nombre;
	private int edad;
	
	public Animal(String nombre, int edad) {
		super();
		this.nombre = nombre;
		this.edad = edad;
	}
	public void saludar() {
		if(this instanceof Perro) {
			System.out.println(this.nombre + " dice ¡Guau!");
		}else if (this instanceof Gato){
			System.out.println(this.nombre + " dice ¡Miau!");
		}
		
	}
	
	
}
