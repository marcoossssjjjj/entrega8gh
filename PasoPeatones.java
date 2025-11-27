package ejercicios;

/*ejercicio 2 examen junio 2018 ADSW
* Concurrencia
* Preparacion para el parcial 2 */

//MONITOR

public class PasoPeatones {
	private int nCoches;
	private int nPeatones;
	private int nPeatonesEsperando;
	
	public PasoPeatones(int nCoches, int nPeatones, int nPeatonesEsperando) {
		this.nCoches=0;
		this.nPeatones=0;
		this.nPeatonesEsperando=0;
	}
	
	public synchronized void entrarCoche(int idCoche) {
		while(nPeatonesEsperando>0||nPeatones>0) {
			try {
				wait();
			} catch(InterrumpedException e) {}
		}
		nCoches++;
	}

	public synchronized void salirCoche(int idCoche) {
		nCoches--;
		notifyAll();
	}
	
	public synchronized void entrarPeaton(int idPeaton) {
		nPeatonesEsperando++;
		while(nCoches>0) {
			try {
				wait();
			} catch(InterrumpedException e) {}
		}
		nPeatones++;
		nPeatonesEsperando--;
	}

	public synchronized void salirPeaton(int idPeaton) {
		nPeatones--;
		notifyAll();
	}
	
}