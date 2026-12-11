package com.krakedev.figuras;

public class Graficador {
	
	public void graficar(Figuras figuras) {
		int perimetro = figuras.calcularPerimetro();
		double area = figuras.calcularArea();

		System.out.println("Graficando " + figuras.getNombre()
				+ " de color " + figuras.getColor()
				+ " con perímetro " + perimetro
				+ " y área " + area);
	}
}

