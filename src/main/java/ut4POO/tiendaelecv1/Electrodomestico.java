package ut4POO.tiendaelecv1;

public class Electrodomestico {
	
	protected static final Marca MARCA_BASE = Marca.Bosch;
	protected static final String MODELO_BASE = "7200";
	protected static final double PRECIO_ELECTRO_BASE = 400;
	protected static final String COLOR_BASE = "gris";
	protected static final double POTENCIA_BASE = 2300;
	protected static final int HORAS_BASE = 1;
	protected static final int DIAS_BASE = 3;
	protected static final double PRECIO_ENERGIA_BASE = 0.40397;
	
	private Marca sMarca;
	private String sModel;
	private double dPrecioElectrodom;
	private String sColor;
	
	protected double dPotencia;
	protected int iHoras;
	protected int iDias;
	protected double dPrecioEnergia;
	
	
	
	public Electrodomestico() {
		this(MARCA_BASE, MODELO_BASE, PRECIO_ELECTRO_BASE, COLOR_BASE, POTENCIA_BASE, HORAS_BASE, DIAS_BASE, PRECIO_ENERGIA_BASE);
	}

	public Electrodomestico(Marca sMarca, String sModel, double dPrecioElectrodom, String sColor, double dPotencia,
			int iHoras, int iDias, double dPrecioEnergia) {
		super();
		this.sMarca = sMarca;
		this.sModel = sModel;
		this.dPrecioElectrodom = dPrecioElectrodom;
		this.sColor = sColor;
		this.dPotencia = dPotencia;
		this.iHoras = iHoras;
		this.iDias = iDias;
		this.dPrecioEnergia = dPrecioEnergia;
	}
	
	public Electrodomestico(Marca sMarca, String sModel, double dPrecioElectrodom) {
		this(sMarca, sModel, dPrecioElectrodom, COLOR_BASE, POTENCIA_BASE, HORAS_BASE, DIAS_BASE, PRECIO_ENERGIA_BASE);
	}
	
	public double consumoAnual() {		
		return (this.dPotencia/1000)*iHoras*iDias*dPrecioElectrodom;
	}
	
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
			}
		if(!(obj instanceof Electrodomestico)) {
			return false;
			}
		Electrodomestico otroElec = (Electrodomestico) obj;
		//return Double.compare(this.consumoAnual(), otroElec.consumoAnual() );
		return this.consumoAnual() == otroElec.consumoAnual();
	}
	

	@Override
	public String toString() {
		return "Electrodomestico [sMarca=" + sMarca + ", sModel=" + sModel + ", dPrecioElectrodom=" + dPrecioElectrodom
				+ ", sColor=" + sColor + ", dPotencia=" + dPotencia + ", iHoras=" + iHoras + ", iDias=" + iDias
				+ ", dPrecioEnergia=" + dPrecioEnergia + "]";
	}

	
	
	
	
	
}
