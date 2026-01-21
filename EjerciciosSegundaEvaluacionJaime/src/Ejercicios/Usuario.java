package Ejercicios;

import java.math.BigDecimal;

public class Usuario {
	//Propiedades
	private String nombre;
	private String apellidos;
	private String telefono;
	//cuota comun y es una moneda
	private BigDecimal cuota;
	
	public Usuario(String nombre, String apellidos, String telefono) {
		super();
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
		cuota=new BigDecimal("29.99");
	}

	
	public Usuario(String nombre, String apellidos, String telefono, BigDecimal cuota) {
		this(nombre,apellidos,telefono);
		this.cuota = cuota;
	}


	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public BigDecimal getCuota() {
		return cuota;
	}

	public void setCuota(BigDecimal cuota) {
		this.cuota = cuota;
	}

	@Override
	public String toString() {
		return "Cliente [nombre=" + this.nombre + ", apellidos=" + this.apellidos +" cuota"+this.cuota+ "]";
	}
	
	
	
}
