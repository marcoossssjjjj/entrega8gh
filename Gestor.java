package ejercicios;

/*ejercicio 3 examen junio 2016 ADSW
* Concurrencia
* Preparacion para el parcial 2 */

//MONITOR

public class Gestor {
	private int turnoActual=0;
	private int ultTurnoDado=0;
	public synchronized int getTurno() {
		ultTurnoDado++;
		return ultTurnoDado;
	}
	public synchronized void avanzaTurno() {
		if(turnoActual<=ultTurnoDado)
			turnoActual++;
	}
	public synchronized void getActual() {
		return turnoActual;
	}
}
