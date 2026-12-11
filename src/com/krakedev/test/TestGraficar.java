package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figuras;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;
import com.krakedev.figuras.Hexagono;

public class TestGraficar {

	public static void main(String[] args) {
		Graficador graficador = new Graficador();

		Figuras figuraCuadrado = new Cuadrado("Cuadrado", "Azul", 5);
		Cuadrado cuadrado = new Cuadrado("Cuadrado", "Rojo", 5);
		Rectangulo rectangulo = new Rectangulo("Rectángulo", "Verde", 6, 4);
		Triangulo triangulo = new Triangulo("Triángulo", "Amarillo", 6, 4, 5, 5, 6);
		TrianguloRectangulo trianguloRectangulo = new TrianguloRectangulo("Triángulo Rectángulo", "Morado", 3.0, 4.0);
		Hexagono hexagono = new Hexagono("Hexágono","Azul", 6);

		graficador.graficar(figuraCuadrado);
		graficador.graficar(cuadrado);
		graficador.graficar(rectangulo);
		graficador.graficar(triangulo);
		graficador.graficar(trianguloRectangulo);
		graficador.graficar(hexagono);
	}

}
