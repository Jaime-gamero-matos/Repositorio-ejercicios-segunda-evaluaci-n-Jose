package cochePaquete;

public class Puerta {
	private Ventana ventanaPuerta;
	private boolean estadoDeApertura;
	public Puerta(Ventana ventanaPuerta) {
		super();
		this.ventanaPuerta = ventanaPuerta;
		this.estadoDeApertura = false;
	}
	public void abrir() {
		this.estadoDeApertura=true;
	}
	public void cerrar() {
		this.estadoDeApertura=false;
	}
	
	
	public Ventana getVentanaPuerta() {
		return ventanaPuerta;
	}
	public void setVentanaPuerta(Ventana ventanaPuerta) {
		this.ventanaPuerta = ventanaPuerta;
	}
	public boolean isEstadoDeApertura() {
		return estadoDeApertura;
	}
	public void setEstadoDeApertura(boolean estadoDeApertura) {
		this.estadoDeApertura = estadoDeApertura;
	}
	
	
}
