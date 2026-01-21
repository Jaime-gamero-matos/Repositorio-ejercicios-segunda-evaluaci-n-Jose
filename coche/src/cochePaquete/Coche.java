package cochePaquete;

public class Coche {
	private Motor motorCoche;
	private Puerta PuertaIzquierda;
	private Puerta PuertaDerecha;
	private Rueda ruedaDelanteraIzquierda;
	private Rueda ruedaDelanteraDerecha;
	private Rueda ruedaTraseraIzquierda;
	private Rueda ruedaTraseraDerecha;
	public Coche(Motor motorCoche, Puerta puertaIzquierda, Puerta puertaDerecha, Rueda ruedaDelanteraIzquierda,
			Rueda ruedaDelanteraDerecha, Rueda ruedaTraseraIzquierda, Rueda ruedaTraseraDerecha) {
		super();
		this.motorCoche = motorCoche;
		PuertaIzquierda = puertaIzquierda;
		PuertaDerecha = puertaDerecha;
		this.ruedaDelanteraIzquierda = ruedaDelanteraIzquierda;
		this.ruedaDelanteraDerecha = ruedaDelanteraDerecha;
		this.ruedaTraseraIzquierda = ruedaTraseraIzquierda;
		this.ruedaTraseraDerecha = ruedaTraseraDerecha;
	}
	public void comprobarInfladoRuedas() {
		if (ruedaDelanteraDerecha.isEstadoDeInflado()==false|| ruedaDelanteraIzquierda.isEstadoDeInflado()==false||ruedaTraseraIzquierda.isEstadoDeInflado()==false|| ruedaTraseraIzquierda.isEstadoDeInflado()==false) {
			System.out.println("El vehiculo no puede circular por que tiene una o varias ruedas desinfladas");
		}
	}
	public void comprobarQueRuedasEstanDesinfladas() {
		if (ruedaDelanteraDerecha.isEstadoDeInflado()==false) {
			System.out.println("la rueda delantera derecha esta desinflada");
		}
		if (ruedaDelanteraIzquierda.isEstadoDeInflado()==false) {
			System.out.println("la rueda delantera derecha esta desinflada");
		}
		if (ruedaTraseraIzquierda.isEstadoDeInflado()==false) {
			System.out.println("la rueda delantera derecha esta desinflada");
		}
		if (ruedaTraseraDerecha.isEstadoDeInflado()==false) {
			System.out.println("la rueda delantera derecha esta desinflada");
		}else {
			System.out.println("todas las ruedas estan infladas");
		}
	}
	
	
	public Motor getMotorCoche() {
		return motorCoche;
	}
	public void setMotorCoche(Motor motorCoche) {
		this.motorCoche = motorCoche;
	}
	public Puerta getPuertaIzquierda() {
		return PuertaIzquierda;
	}
	public void setPuertaIzquierda(Puerta puertaIzquierda) {
		PuertaIzquierda = puertaIzquierda;
	}
	public Puerta getPuertaDerecha() {
		return PuertaDerecha;
	}
	public void setPuertaDerecha(Puerta puertaDerecha) {
		PuertaDerecha = puertaDerecha;
	}
	public Rueda getRuedaDelanteraIzquierda() {
		return ruedaDelanteraIzquierda;
	}
	public void setRuedaDelanteraIzquierda(Rueda ruedaDelanteraIzquierda) {
		this.ruedaDelanteraIzquierda = ruedaDelanteraIzquierda;
	}
	public Rueda getRuedaDelanteraDerecha() {
		return ruedaDelanteraDerecha;
	}
	public void setRuedaDelanteraDerecha(Rueda ruedaDelanteraDerecha) {
		this.ruedaDelanteraDerecha = ruedaDelanteraDerecha;
	}
	public Rueda getRuedaTraseraIzquierda() {
		return ruedaTraseraIzquierda;
	}
	public void setRuedaTraseraIzquierda(Rueda ruedaTraseraIzquierda) {
		this.ruedaTraseraIzquierda = ruedaTraseraIzquierda;
	}
	public Rueda getRuedaTraseraDerecha() {
		return ruedaTraseraDerecha;
	}
	public void setRuedaTraseraDerecha(Rueda ruedaTraseraDerecha) {
		this.ruedaTraseraDerecha = ruedaTraseraDerecha;
	}
	@Override
	public String toString() {
		return "Coche [motorCoche=" + motorCoche + ", PuertaIzquierda=" + PuertaIzquierda + ", PuertaDerecha="
				+ PuertaDerecha + ", ruedaDelanteraIzquierda=" + ruedaDelanteraIzquierda + ", ruedaDelanteraDerecha="
				+ ruedaDelanteraDerecha + ", ruedaTraseraIzquierda=" + ruedaTraseraIzquierda + ", ruedaTraseraDerecha="
				+ ruedaTraseraDerecha + "]";
	}
	
}
