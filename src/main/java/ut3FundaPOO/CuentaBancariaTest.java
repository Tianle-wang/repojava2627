package ut3FundaPOO;

public class CuentaBancariaTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CuentaBancaria cuenta = new CuentaBancaria("Tianle", 1000);
		System.out.println(cuenta.toString());
		System.out.println("Ingresa 500€");
		cuenta.ingresar(-100);
		System.out.println("Retirar 200€");
		cuenta.retirar(1500);
		System.out.println("El saldo actual de " +  cuenta.getTitular() + " es: " + cuenta.getSaldo());
	}

}
