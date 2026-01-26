package pOO;

public class Jugador {
	private String nombre;
	private String posicion;
	
	
	public Jugador(String nombre, String posicion) {
		super();
		this.nombre = nombre;
		this.posicion = posicion;
	}
	public void cambiarPosicion(String posicionNueva) {
		this.posicion=posicionNueva;
	}

	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getPosicion() {
		return posicion;
	}


	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}
	@Override
	public String toString() {
		return "Jugador [nombre=" + nombre + ", posicion=" + posicion + "]";
	}
	
	
}
