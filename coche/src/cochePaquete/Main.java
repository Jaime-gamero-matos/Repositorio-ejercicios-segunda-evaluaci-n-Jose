package cochePaquete;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Motor motorCoche=new Motor();
		Ventana ventanaPuertaIzquierda= new Ventana();
		Puerta puertaIzquierda= new Puerta(ventanaPuertaIzquierda);
		Ventana ventanaPuertaDerecha= new Ventana();
		Puerta puertaDerecha= new Puerta(ventanaPuertaDerecha);
		Rueda ruedaDelanteraIzquierda=new Rueda();
		Rueda ruedaDelanteraDerecha=new Rueda();
		Rueda ruedaTraseraIzquierda=new Rueda();
		Rueda ruedaTraseraDerecha=new Rueda();
		Coche coche= new Coche(motorCoche, puertaIzquierda, puertaDerecha, ruedaDelanteraIzquierda, ruedaDelanteraDerecha, ruedaTraseraIzquierda, ruedaTraseraDerecha);
		ruedaTraseraDerecha.desInflar();
		coche.comprobarInfladoRuedas();
		
		
	}

}
