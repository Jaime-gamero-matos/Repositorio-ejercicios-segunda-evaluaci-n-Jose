package pOO;

import java.util.Arrays;

public class Equipo {
	private String nombre;
	private Jugador [] jugadores;
	
	
	public Equipo(String nombre, Jugador[] jugadores) {
		super();
		this.nombre = nombre;
		this.jugadores = jugadores;
	}
	
	public void aniadirJugador(Jugador jugadorAAmiadir) {
		Jugador [] listaJugadorAñadido= new Jugador [this.jugadores.length+1];
		for (int i = 0; i < this.jugadores.length; i++) {
			listaJugadorAñadido[i]=this.jugadores[i];
		}
		listaJugadorAñadido[listaJugadorAñadido.length-1]=jugadorAAmiadir;
		this.jugadores=listaJugadorAñadido;
	}
	public void mostratEquipo() {
		for (int i = 0; i < jugadores.length; i++) {
			System.out.println(this.jugadores[i].toString());
		}
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Jugador[] getJugadores() {
		return jugadores;
	}
	public void setJugadores(Jugador[] jugadores) {
		this.jugadores = jugadores;
	}
	
}
