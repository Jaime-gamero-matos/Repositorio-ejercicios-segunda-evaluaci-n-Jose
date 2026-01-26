package pOO;

import java.math.BigDecimal;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Persona persona1=new Persona("Ricardo", 38);
//		persona1.saludar();
//		System.out.println("¿"+persona1.getNombre()+" es mayor de edad?: "+ persona1.verificarMayoriaEdad());
//		Calculadora calculadora1= new Calculadora(8, 2);
//		System.out.println(calculadora1.sumar());
//		System.out.println(calculadora1.restar());
//		System.out.println(calculadora1.multiplicar());
//		System.out.println(calculadora1.dividir());
//		Libro libro1= new Libro("Dejame que te cuente", "Jorge Bucay", 249);
//		libro1.mostrarInfo();
//		System.out.println("el titulo "+libro1.getTitulo() + " ¿es un titulo largo?: "+ libro1.esLargo());
//		CuentaBancaria cuentaBancaria1= new CuentaBancaria("Nerea", new BigDecimal(1200));
//		cuentaBancaria1.retirarSaldo(new BigDecimal(1500));
//		cuentaBancaria1.mostrarSaldo();
//		cuentaBancaria1.ingresar(new BigDecimal(1300));
//		cuentaBancaria1.mostrarSaldo();
//		cuentaBancaria1.retirarSaldo(new BigDecimal(900));
//		cuentaBancaria1.mostrarSaldo();
//		Rectangulo rectangulo1= new Rectangulo(20, 20);
//		System.out.println(rectangulo1.calcularArea());
//		System.out.println(rectangulo1.calcularPerimetro());
//		System.out.println("¿es un cuadrado? "+rectangulo1.esCuadrado());
//		double [] notasVanessa= {8.3,3.5,5.5};
//		Estudiante estudiante1= new Estudiante("Vanessa", notasVanessa);
//		System.out.println(estudiante1.calcularPromedio());
//		estudiante1.agregarCalificacion(6);
//		System.out.println(estudiante1.getCalificaciones);
		 // Crear jugadores
        Jugador j1 = new Jugador("Messi", "Delantero");
        Jugador j2 = new Jugador("Busquets", "Centrocampista");
        Jugador j3 = new Jugador("Ter Stegen", "Portero");

        // Crear un array inicial de jugadores
        Jugador[] jugadoresIniciales = { j1, j2 };

        // Crear el equipo
        Equipo equipo = new Equipo("FC Barcelona", jugadoresIniciales);

        // Mostrar equipo inicial
        System.out.println("Equipo inicial:");
        equipo.mostratEquipo();

        // Añadir un nuevo jugador
        equipo.aniadirJugador(j3);

        // Cambiar posición a un jugador
        j3.cambiarPosicion("Portero titular");

        // Mostrar equipo después de añadir jugador
        System.out.println("\nEquipo después de añadir un jugador:");
        equipo.mostratEquipo();
	
	}

}
