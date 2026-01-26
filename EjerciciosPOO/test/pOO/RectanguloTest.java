package pOO;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class RectanguloTest {

	@Test
	public void calcularAreaTest() {
		Rectangulo rectanguloPrueba= new Rectangulo(10, 20);
		int areaRectangulo= rectanguloPrueba.calcularArea();
		assertEquals(200, areaRectangulo, "el area deberia ser de 200");
	}

}
