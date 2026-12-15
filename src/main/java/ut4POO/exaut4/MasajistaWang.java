package ut4POO.exaut4;

public class MasajistaWang extends IntegranteSeleccionWang{
	private String titulacion;
	private int aniosExperiencia;
	
	
	
	public MasajistaWang(int id, String nombre, String apellidos, int edad, String titulacion, int aniosExperiencia) {
		super(id, nombre, apellidos, edad);
		this.titulacion = titulacion;
		this.aniosExperiencia = aniosExperiencia;
	}

	public void darMasaje() {
		System.out.println("Masajear");
	}

	@Override
	public String toString() {
		return "MasajistaWang [titulacion=" + titulacion + ", aniosExperiencia=" + aniosExperiencia + "]";
	}
	
	

}
