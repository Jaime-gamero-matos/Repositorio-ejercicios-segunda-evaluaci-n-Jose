package pOO;

public class Rectangulo {
	private int alto;
	private int ancho;
	
	
	public Rectangulo(int alto, int ancho) {
		super();
		this.alto = alto;
		this.ancho = ancho;
	}
	public int calcularArea() {
		return this.alto*this.ancho;
	}
	public boolean esCuadrado() {
		if (this.alto==this.ancho) {
			return true;
		}else {
			return false;
		}
	}
	public int calcularPerimetro() {
		return 2* (this.ancho+this.alto);
	}
	
	public int getAlto() {
		return alto;
	}
	public void setAlto(int alto) {
		this.alto = alto;
	}
	public int getAncho() {
		return ancho;
	}
	public void setAncho(int ancho) {
		this.ancho = ancho;
	}
	
	
}
