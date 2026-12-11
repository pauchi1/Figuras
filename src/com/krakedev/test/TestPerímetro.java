package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Rectangulo;

public class TestPerímetro {

	public static void main(String[] args) {
		Cuadrado cuadrado = new Cuadrado("Cuadrado", "Rojo", 5);
		Rectangulo rectangulo = new Rectangulo("Rectángulo", "Verde", 6, 4);

		int perimetroCuadrado = cuadrado.calcularPerimetro();
		int perimetroRectangulo = rectangulo.calcularPerimetro();

		System.out.println("Perímetro del cuadrado : " + perimetroCuadrado);
		System.out.println("Perímetro del rectángulo : " + perimetroRectangulo);
	}
}
