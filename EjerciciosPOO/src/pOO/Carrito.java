package pOO;

import java.math.BigDecimal;

public class Carrito {
	private Producto [] ListaProductos;

	public Carrito(Producto[] listaProductos) {
		super();
		ListaProductos = listaProductos;
	}

	public void agregarProducto(Producto productoAAniadir) {
		Producto[] listaProductoAniadido= new Producto[this.ListaProductos.length+1];
		for (int i = 0; i < this.ListaProductos.length; i++) {
			listaProductoAniadido[i]=this.ListaProductos[i];
		}
		listaProductoAniadido[listaProductoAniadido.length-1]=productoAAniadir;
		this.ListaProductos= listaProductoAniadido;
	}
	
	public BigDecimal calcularTotalCompra() {
		BigDecimal totalCompra=new BigDecimal(0);
		for (int i = 0; i < ListaProductos.length; i++) {
			totalCompra= totalCompra.add(ListaProductos[i].getPrecio());
		}
		return totalCompra;
	}
	
	public BigDecimal aplicarDescuento( int descuento) {
		BigDecimal descuentoAplicado=new BigDecimal(0);
		BigDecimal totalCompra=new BigDecimal(carrito.calcularTotalCompra());
		return descuentoAplicado=totalCompra.subtract(totalCompra.multiply(BigDecimal.valueOf(descuento/100)));
		
		
	}
	
	public Producto[] getListaProductos() {
		return ListaProductos;
	}
	
	public void setListaProductos(Producto[] listaProductos) {
		ListaProductos = listaProductos;
	}
	
	
}
