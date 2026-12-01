package ut3FundaPOO;

public class ClaseCoche {
	/*atibutos en min y privados */
	private String sColor;
	private int iVelocidad;
	private double dTamanyo;
	
	/*constructor para poder construir los objetos: públicos */
	
	public ClaseCoche(String paramColorCoche, int paramVelCoche, double paramTamanyo) {
		this.sColor = paramColorCoche;
		this.iVelocidad = paramVelCoche;
		this.dTamanyo = paramTamanyo;
	}
	
	public void setColor(String elNuevoColorQueQuieroPoner) {
		this.sColor = elNuevoColorQueQuieroPoner;
	}
	
	public String getsColor() {
		return sColor;
	}
	
	public void setVelocidad(int nuevaVelocidad) {
		this.iVelocidad = nuevaVelocidad;
	}
	
	public int getiVelocidad() {
		return iVelocidad;
	}
	
	public void setTamanyo(double nuevoTamanyo) {
		this.dTamanyo = nuevoTamanyo;
	}
	
	public double getdTamanyo() {
		return dTamanyo;
	}
	//Alt+Shift+s

	@Override
	public String toString() {
		return "ClaseCoche [sColor=" + sColor + ", iVelocidad=" + iVelocidad + ", dTamanyo=" + dTamanyo + "]";
	}
	
	//Métodos propios
	public void acelerar() {
		iVelocidad += 20; 
	}
	
	public void pintar() {
		sColor = "Verde";
	}
	
	public void tunear(String nuevoColor, double nuevoTamanyo) {
		sColor = nuevoColor;
		dTamanyo = nuevoTamanyo;
	}
	
	
	
}
