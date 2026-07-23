package com.krakedev;

public class TestCuadrado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Cuadrado c1 = new Cuadrado();
		c1.lado = 4;

		Cuadrado c2 = new Cuadrado();
		c2.lado = 8;

		Cuadrado c3 = new Cuadrado();
		c3.lado = 10;

		int resultadoArea;
		int resultadoPerimetro;

		resultadoArea = c1.calcularArea();
		resultadoPerimetro = c1.calcularPerimetro();
		System.out.println("Cuadrado 1");
		System.out.println("Área: " + resultadoArea);
		System.out.println("Perímetro: " + resultadoPerimetro);

		resultadoArea = c2.calcularArea();
		resultadoPerimetro = c2.calcularPerimetro();
		System.out.println("\nCuadrado 2");
		System.out.println("Área: " + resultadoArea);
		System.out.println("Perímetro: " + resultadoPerimetro);

		resultadoArea = c3.calcularArea();
		resultadoPerimetro = c3.calcularPerimetro();
		System.out.println("\nCuadrado 3");
		System.out.println("Área: " + resultadoArea);
		System.out.println("Perímetro: " + resultadoPerimetro);

	}

}
