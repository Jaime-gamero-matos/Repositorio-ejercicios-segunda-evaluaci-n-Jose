package cochePaquete;

public class Rueda {
	private boolean estadoDeInflado;

	public Rueda() {
		super();
		this.estadoDeInflado = true;
	}
	public void inflar() {
		this.estadoDeInflado=true;
	}
	public void desInflar() {
		this.estadoDeInflado=false;
	}
	public boolean isEstadoDeInflado() {
		return estadoDeInflado;
	}

	public void setEstadoDeInflado(boolean estadoDeInflado) {
		this.estadoDeInflado = estadoDeInflado;
	}
	
}
