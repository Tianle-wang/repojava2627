package ut5POOAvanzada.formadepago;

public class TransferenciaBancariaTianle extends MetodoPagoAbstractTianle{
	private String numeroCuentaOrigen;
	private String numeroCuentaDestino;
	private String bancoDestino;
	
	public TransferenciaBancariaTianle(String referenciaTransaccion, String numeroCuentaOrigen, String numeroCuentaDestino, String bancoDestino) {
		super(referenciaTransaccion);
		this.numeroCuentaOrigen = numeroCuentaOrigen;
		this.numeroCuentaDestino = numeroCuentaDestino;
		this.bancoDestino = bancoDestino;
	}
	
	public boolean procesarPago(double cantidad) {
		return false;
	}

	public boolean reembolsarPago(double cantidad) {
		return false;
	}
	
	public String generarRecibo() {
		return "";
	}

	@Override
	public String toString() {
		return "TransferenciaBancariaTianle [numeroCuentaOrigen=" + numeroCuentaOrigen + ", numeroCuentaDestino="
				+ numeroCuentaDestino + ", bancoDestino=" + bancoDestino + "]";
	}

	
	
	
	
}
