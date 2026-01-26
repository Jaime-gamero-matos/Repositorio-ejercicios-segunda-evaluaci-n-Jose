package pOO;

import java.math.BigDecimal;

public class CuentaBancaria {
	private String titular;
	private BigDecimal saldo;

	public CuentaBancaria(String titular, BigDecimal saldo) {
		super();
		this.titular = titular;
		this.saldo = saldo;
	}
	
	
	public void ingresar(BigDecimal ingreso) {
		this.saldo=this.saldo.add(ingreso);
	}
	
	public void retirarSaldo(BigDecimal cantidadARetirar) {
		if (cantidadARetirar.compareTo(this.saldo)>0) {
			this.saldo=BigDecimal.valueOf(0);
		}else {
			this.saldo=this.saldo.subtract(cantidadARetirar);
		}
	}
	
	public void mostrarSaldo() {
		System.out.println("la cuenta de " +this.titular+" tiene un saldo total de "+this.saldo);
	}
	
	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}
	
}
