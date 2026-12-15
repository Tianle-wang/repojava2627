package ut5POOAvanzada.formadepago;

import java.time.LocalDateTime;

public abstract class MetodoPagoAbstractTianle {
	protected String referenciaTransaccion;
	protected LocalDateTime fechaTransaccion;
	
	public MetodoPagoAbstractTianle(String referenciaTransacción) {
		super();
		this.referenciaTransaccion = referenciaTransacción;
		this.fechaTransaccion = LocalDateTime.now();
	}
	
	public abstract boolean procesarPago(double cantidad);
	
	public abstract boolean reembolsarPago(double cantidad);
	
	public String generarRecibo() {
		return referenciaTransaccion;
	}
	
	public String getReferenciaTransaccion() {
		return "";
	}

	@Override
	public String toString() {
		return "MetodoPagoAbstractTianle [referenciaTransacción=" + referenciaTransaccion + ", fechaTransaccion="
				+ fechaTransaccion + "]";
	}
	
	
	
	

}
