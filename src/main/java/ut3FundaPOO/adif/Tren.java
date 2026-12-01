package ut3FundaPOO.adif;

public class Tren {
	private Locomotora locomotora;
	private Maquinista responsable;
	private int numVagones = 0;
	private Vagon vagon1;
	private Vagon vagon2;
	private Vagon vagon3;
	private Vagon vagon4;
	private Vagon vagon5;
	
	public Tren(Locomotora locomotora, Maquinista responsable) {
		super();
		this.locomotora = locomotora;
		this.responsable = responsable;
	}
	
	public void enganchaVagon(Vagon vagonAEnganchar) {
		if(numVagones == 0) {
			vagon1 = vagonAEnganchar;
		}
		if(numVagones == 1) {
			vagon2 = vagonAEnganchar;
		}
		if(numVagones == 2) {
			vagon3 = vagonAEnganchar;
		}
		if(numVagones == 3) {
			vagon4 = vagonAEnganchar;
		}
		if(numVagones == 4) {
			vagon5 = vagonAEnganchar;
		}
	}
	
	
}
