package ut4POO.encriptador;

public class PwServiceTWTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PwServiceTW servicioEncriptador = new PwServiceTW();
		String password = "osopanda32";
		String passwordEncriptada = servicioEncriptador.encriptarContraseña(password);
		System.out.println("Contraseña encriptada: " + passwordEncriptada);
		System.out.println("¿Es válida la contraseña?: " + servicioEncriptador.verificarContraseña(password, passwordEncriptada));
		
	}

}
