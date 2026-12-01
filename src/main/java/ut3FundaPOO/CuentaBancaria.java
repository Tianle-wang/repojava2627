package ut3FundaPOO;

public class CuentaBancaria {
	
	private static int NumeroCuentas = 0;
	private String titular;
	private double saldo;
	

	public CuentaBancaria(String titular, double saldo) {
		super();
		this.titular = titular;
		this.saldo = saldo;
		NumeroCuentas++;
	}
	
	public static int getNumeroCuentas() {
		return NumeroCuentas;
	}
	
	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	@Override
	public String toString() {
		return "CuentaBancaria [titular=" + titular + ", saldo=" + saldo + "]";
	}
	
	//Métodos propios:
	
	public void ingresar(double ingreso) {
		if(ingreso >= 0) {
			saldo += ingreso;
		}else {
			System.out.println("El número tiene que ser positivo.");
		}
	}
	
	public void retirar(double retiro) {
		if(retiro >=0 && saldo >= retiro) {
			saldo -= retiro;
		}else {
			System.out.println("No hay suficiente dinero o número negativo.");
		}
	}
	
	
}
