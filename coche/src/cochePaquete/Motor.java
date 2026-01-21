package cochePaquete;

public class Motor {
	private boolean encendido;

	public Motor() {
		super();
		this.encendido = false;
	}
	public void encender() {
		this.encendido=true;
	}
	public void apagar() {
		this.encendido=false;
	}
	public boolean isEncendido() {
		return encendido;
	}

	public void setEncendido(boolean encendido) {
		this.encendido = encendido;
	}
	
	
}
