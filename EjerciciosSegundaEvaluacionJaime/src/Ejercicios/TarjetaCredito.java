package Ejercicios;

import java.math.BigDecimal;

public class TarjetaCredito {
	private long id;
	private Usuario usuario;
	private BigDecimal saldoDispuesto;
	private static BigDecimal limiteDisponible=new BigDecimal(1500);
	
	// Objeto Basico java:
	// todos las propiedades private
	// constructores, todos los que necesites
	// get&set los que necesites
	// toString para comodidad
	
	// Enunciado: Un usuario siempre tiene un limite disponible de 1500 euros
	// pero puede cambiar esta cantidad, tanto al crear la tarjeta como durante
	// la vida util. El limite no se puede reducir a una cantidad inferir al saldo
	// dispuesto en el momento del cambio
	
	/**
	 * aplica un cargo de la cantidad indicada en el saldoDispuesto
	 * @param ingreso la cantidad a sumar
	 * @return true si la cifra sumada al saldo dispuesto no supera o iguala 
	 * al limite disponible y false en caso contrario
	 */
//	construtor
	public TarjetaCredito(long id, Usuario usuario, BigDecimal saldoDispuesto) {
		super();
		this.id = id;
		this.usuario = usuario;
		this.saldoDispuesto = saldoDispuesto;
	}
	public boolean operacion(BigDecimal ingreso) {
		boolean resultado=false;
		saldoDispuesto=saldoDispuesto.add(ingreso);
		if (saldoDispuesto.compareTo(limiteDisponible)==0 || saldoDispuesto.compareTo(limiteDisponible)==1) {
			resultado=true;
		}
		return resultado;
		
	}
//	getters & setters

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public BigDecimal getSaldoDispuesto() {
		return saldoDispuesto;
	}

	public void setSaldoDispuesto(BigDecimal saldoDispuesto) {
		this.saldoDispuesto = saldoDispuesto;
	}

	public static BigDecimal getLimiteDisponible() {
		return limiteDisponible;
	}

	public static void setLimiteDisponible(BigDecimal limiteDisponible) {
		TarjetaCredito.limiteDisponible = limiteDisponible;
	}
//	tostring
	@Override
	public String toString() {
		return "TarjetaCredito [id=" + id + ", usuario=" + usuario + ", saldoDispuesto=" + saldoDispuesto + "]";
	}


}
