package ejercicios;

/*ejercicio 3 examen junio 2016 ADSW
* Concurrencia
* Preparacion para el parcial 2 */

//HEBRA

public class Cliente extends Thread{
	private Gestor gestor;
	public Cliente(Gestor gestor) {
		this.gestor=gestor;
	}
	
	public void run() {
		int miTurno=gestor.getTurno();
		int turnoActual;
		while (miTurno>=turnoActual) {
			turnoActual=gestor.getActual();
			if(turnoActual==miTurno) {
				BIP();
				BIP();
				return;
			}
			if(miTurno-turnoActual<5)
				BIP();
			try {
				sleep(10000);
			} catch(InterrumpedException e) {}
		}
			
	}

}
