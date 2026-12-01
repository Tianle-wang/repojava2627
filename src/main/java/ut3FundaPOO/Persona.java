package ut3FundaPOO;

public class Persona {
	//atributos
	private String nombre;
	private int edad;
	private double estatura;
	
	//1- Genera el constructor
	public Persona(String nuevoNombre, int nuevoEdad, double nuevaEstatura) {
		this.nombre = nuevoNombre;
		this.edad = nuevoEdad;
		this.estatura = nuevaEstatura;
	}
	
	//2- Genera los getter y setter 
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getEstatura() {
		return estatura;
	}

	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}

	
	//3- Genera el toString()
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", estatura=" + estatura + "]";
	}
	
	/* Método que dice hola mi nombre encantado de saludarte*/
	public void saludar() {
		System.out.println("Hola " + nombre + " encantado de saludarte. ");
	}
	
	
	/*Método que añade un año a la persona*/
	public void cumplirAnyos() {
		edad +=1; 
	}
	
	/*Método crecer*/
	public void crecer(double incremento) {
		estatura = estatura + incremento; 
	}

	
	

}
