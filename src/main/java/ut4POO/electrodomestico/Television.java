package ut4POO.electrodomestico;

public class Television extends Electrodomestico {
	protected static final int RESOLUCION_BASE = 30;
	private int iResolucion;
	
	public Television() {
		this(RESOLUCION_BASE);
	}
	
	public Television(int paramResolucion) {
		super(MARCA_BASE, MODELO_BASE, PRECIO_ELECTRO_BASE, COLOR_BASE, POTENCIA_BASE, HORAS_BASE, DIAS_BASE, PRECIO_ENERGIA_BASE);
		this.iResolucion = paramResolucion;
	}
	
	public double consumoAnual() {
		double dConsumo = super.consumoAnual();
		return dConsumo = (iResolucion > 50 ) ? dConsumo += 30 : dConsumo;
	}
	
}
