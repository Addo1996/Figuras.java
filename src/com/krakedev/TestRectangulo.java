package com.krakedev;

public class TestRectangulo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Rectangulo r1 = new Rectangulo();
		r1.base = 4;
		r1.altura = 2;

		Rectangulo r2 = new Rectangulo();
		r2.base = 8;
		r2.altura = 5;

		Rectangulo r3 = new Rectangulo();
		r3.base = 10;
		r3.altura = 6;

		System.out.println("Perímetro del rectángulo 1: " + r1.calcularPerimetro());
		System.out.println("Perímetro del rectángulo 2: " + r2.calcularPerimetro());
		System.out.println("Perímetro del rectángulo 3: " + r3.calcularPerimetro());

	}

}
