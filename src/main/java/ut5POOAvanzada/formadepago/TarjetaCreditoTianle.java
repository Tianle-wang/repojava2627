package ut5POOAvanzada.formadepago;

public class TarjetaCreditoTianle extends MetodoPagoAbstractTianle{
	private String numeroTarjeta;
	private String titular;
	private String cvv;
	private String fechaVencimiento;
	
	public TarjetaCreditoTianle(String referenciaTransaccion, String numeroTarjeta, String titular, String cvv, String fechaVencimiento) {
		super(referenciaTransaccion);
		this.numeroTarjeta = numeroTarjeta;
		this.titular = titular;
		this.cvv = cvv;
		this.fechaVencimiento = fechaVencimiento;
	}
	
	public boolean procesarPago(double cantidad) {
		return true;
	}
	
	public boolean reembolsarPago(double cantidad) {
		return true;
	}
	
	public String generarRecibo() {
		return "12355";
	}

	@Override
	public String toString() {
		return "TarjetaCreditoTianle [numeroTarjeta=" + numeroTarjeta + ", titular=" + titular + ", cvv=" + cvv
				+ ", fechaVencimiento=" + fechaVencimiento + "]";
	}
	
	
	
	
}
