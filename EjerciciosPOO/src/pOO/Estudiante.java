package pOO;

import java.util.Iterator;

public class Estudiante {
	private String nombre;
	private double [] calificaciones;
	
	public Estudiante(String nombre, double[] calificaciones) {
		super();
		this.nombre = nombre;
		this.calificaciones = calificaciones;
	}
	
	public void agregarCalificacion(double calificacion) {
		double [] calificacionAgregada=new double[this.calificaciones.length+1];
		for (int i = 0; i < this.calificaciones.length; i++) {
			calificacionAgregada[i]=this.calificaciones[i];
		}
		calificacionAgregada[calificacionAgregada.length-1]=calificacion;
		this.calificaciones=calificacionAgregada;
	}
	public double calcularPromedio() {
		double promedio=0;
		for (int i = 0; i < this.calificaciones.length; i++) {
			promedio=promedio+this.calificaciones[i];
		}
		return promedio=promedio/this.calificaciones.length;
	}
	
	public boolean aprobadoOSuspenso() {
		if (calcularPromedio(this.calificaciones)>=5) {
			return true;
		}else {
			return false;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double[] getCalificaciones() {
		return calificaciones;
	}

	public void setCalificaciones(double[] calificaciones) {
		this.calificaciones = calificaciones;
	}
}
	
