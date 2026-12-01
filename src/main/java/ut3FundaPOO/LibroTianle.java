package ut3FundaPOO;

public class LibroTianle {
	
	//Atributos
	private String titulo;
	private String autor;
	private int paginasTotales;
	private int paginasLeidas;
	
	//Constructor
	public LibroTianle(String titulo, String autor, int paginasTotales) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.paginasTotales = paginasTotales;
		this.paginasLeidas = 0;
	}

	//Getters y Setters
	public String getAutor() {
		return this.autor;
	}
	
	public int getPaginasLeidas() {
		return this.paginasLeidas;
	}
	
	public int getPaginasTotales() {
		return this.paginasTotales;
	}

	public String getTitulo() {
		return this.titulo;
	}

	//toString
	@Override
	public String toString() {
		return "LibroTianle [titulo=" + titulo + ", autor=" + autor + ", paginasTotales=" + paginasTotales + "]";
	}
	
	//Métodos
	public void leer(int paginas) {
		if(paginas >= paginasTotales) {
			this.paginasLeidas = paginasTotales;
			System.out.println("Has leído " + paginasLeidas + " de " + paginasTotales + " páginas." );
		}else if(paginas < 0){
			System.out.println("Tiene que ser un numero positivo.");
		}else {
			this.paginasLeidas = paginas;
			System.out.println("Has leído " + paginasLeidas + " de " + paginasTotales + " páginas." );
		}
		
	}
	
	public boolean estaTerminado() {
		if(this.paginasLeidas >= paginasTotales) {
			System.out.println("¡Has terminado el libro!");
			return true;
		}else {
			return false;
		}
	}
	
	public void mostrarInformacion() {
		System.out.println("Título: " + this.titulo);
		System.out.println("Autor: " + this.autor);
		System.out.println("Páginas totales: " + this.paginasTotales);
		System.out.println("Páginas leídas: " + this.paginasLeidas);
	}
	
	
}
