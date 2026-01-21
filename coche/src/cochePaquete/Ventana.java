package cochePaquete;

public class Ventana {
	private boolean estadoDeApertura;

	public Ventana() {
		super();
		this.estadoDeApertura = false;
	}
	public void abrir() {
		this.estadoDeApertura=true;
	}
	public void cerrar() {
		this.estadoDeApertura=false;
	}
	public boolean isEstadoDeApertura() {
		return estadoDeApertura;
	}

	public void setEstadoDeApertura(boolean estadoDeApertura) {
		this.estadoDeApertura = estadoDeApertura;
	}


	
}
