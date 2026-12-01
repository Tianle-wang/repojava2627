package ut3FundaPOO.adif;

public class TrenTest {

	public static void main(String[] args) {
		// Creamos un maquinista
		Maquinista maquinista1 = new Maquinista("Pepe", "73995s", 1500, "superior");
		
		//Creamos un mecanico
		Mecanico mecanico1 = new Mecanico("Iker", "631523541", "Arreglar");
		
		//Creamos una locomotora
		Locomotora locomotora1 = new Locomotora("8521PFB", 560, 2026, mecanico1);
		
		//Creamos un tren
		Tren tren1 = new Tren(locomotora1, maquinista1);
		
		//Creamos vagones
		Vagon vagon1 = new Vagon(85, 1000, 600, "carbón");
		Vagon vagon2 = new Vagon(86, 1000, 450, "cuero");
		
		//Enganchamos vagones
		tren1.enganchaVagon(vagon1);
		tren1.enganchaVagon(vagon2);
	}

}
