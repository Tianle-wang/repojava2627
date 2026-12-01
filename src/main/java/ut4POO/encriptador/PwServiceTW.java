package ut4POO.encriptador;

import org.jasypt.util.password.BasicPasswordEncryptor;

public class PwServiceTW {
	private BasicPasswordEncryptor passwordEncryptor;

	public PwServiceTW() {
		this.passwordEncryptor = new BasicPasswordEncryptor();
	}
	
	/**
	 * Método que recibe una contraseña y la encripta
	 * @param contraseña
	 * @return contraseña encriptada
	 */
	public String encriptarContraseña(String contraseña) {
		return passwordEncryptor.encryptPassword(contraseña);
	}
	/**
	 * 
	 * @param contrasenaEnPlano
	 * @param pwEncriptada
	 * @return si en la contraseña válida
	 */
	public boolean verificarContraseña(String contrasenaEnPlano, String pwEncriptada) {
		return passwordEncryptor.checkPassword(contrasenaEnPlano, pwEncriptada);
	}

}
