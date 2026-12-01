package ut3FundaPOO;

public class LibroTianleTest {

	public static void main(String[] args) {
		LibroTianle libro1 = new LibroTianle("Cien años de soledad", "Gabriel García Márquez", 417 );
		libro1.mostrarInformacion();
		libro1.leer(100);
		libro1.estaTerminado();
		libro1.leer(200);
		libro1.estaTerminado();
		libro1.leer(417);
		libro1.estaTerminado();
		libro1.mostrarInformacion();
		
	}

}
