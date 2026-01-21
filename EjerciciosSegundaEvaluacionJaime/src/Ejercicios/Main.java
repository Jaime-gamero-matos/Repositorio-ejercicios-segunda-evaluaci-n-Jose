package Ejercicios;

import java.math.BigDecimal;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Usuario usuario1= new Usuario("Mateo", "Nuñez", "645324893");
		TarjetaCredito tarjeta1=new TarjetaCredito(1, usuario1,new BigDecimal(1300));
		System.out.println(usuario1.toString());
		System.out.println(tarjeta1.toString());
		System.out.println(tarjeta1.getLimiteDisponible());
		tarjeta1.setLimiteDisponible(new BigDecimal(2000));
		System.out.println(tarjeta1.getLimiteDisponible());
	}

}
