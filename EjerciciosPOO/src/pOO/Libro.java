package pOO;

public class Libro {
	private String titulo;
	private String autor;
	private int paginas;
	
	public Libro(String titulo, String autor, int paginas) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.paginas = paginas;
	}

	public void mostrarInfo() {
		System.out.println("El libro "+ this.titulo+" es una entrega de "+ this.autor+" que tiene un total de "+ this.paginas +" paginas");
	}
	public boolean esLargo() {
		if (this.paginas>300) {
			return true;
		}else {
			return false;
		}
	}
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getPaginas() {
		return paginas;
	}

	public void setPaginas(int paginas) {
		this.paginas = paginas;
	}
	
	
}
