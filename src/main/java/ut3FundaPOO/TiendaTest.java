package ut3FundaPOO;

public class TiendaTest {

	public static void main(String[] args) {
		Perro perro1 = new Perro("Pepe", 2, "Bulldog");
		Cliente cliente1 = new Cliente("Tianle", "Madrid");
		Tienda tienda1 = new Tienda("Mascotas", "Madrid");
		cliente1.comprarPerro(perro1);
	    tienda1.agregarCliente(cliente1);

	    perro1.hacerRuido();
	    System.out.println(tienda1.toString());	
	}

}
