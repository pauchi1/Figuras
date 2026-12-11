package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		Cuadrado cuadrado = new Cuadrado("Cuadrado", "Rojo", 4);
		Triangulo triangulo = new Triangulo("Triángulo", "Verde",5,5,5,5,5);

		System.out.println(cuadrado);
		System.out.println(triangulo);
	}
}
