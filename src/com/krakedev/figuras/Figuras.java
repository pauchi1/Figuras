package com.krakedev.figuras;

public abstract class Figuras {

	private String nombre;
	private String color;

	public Figuras(String nombre, String color) {
		this.nombre = nombre;
		this.color = color;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public abstract int calcularPerimetro();

	public abstract double calcularArea();

	@Override
	public String toString() {
		return "Figuras [nombre=" + nombre + ", color=" + color + "]";
	}
}

