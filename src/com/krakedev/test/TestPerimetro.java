package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestPerimetro {
    public static void main(String[] args) {
        Cuadrado c = new Cuadrado("Cuadrado", "Rojo", 5);
        Rectangulo r = new Rectangulo("Rectangulo", "Azul", 4, 6);
        TrianguloRectangulo tr = new TrianguloRectangulo("TrianguloRectangulo", "Verde", 3, 4);
        Hexagono h = new Hexagono("Hexagono", "Negro", 6);

        System.out.println("Perímetro Cuadrado: " + c.calcularPerimetro());
        System.out.println("Perímetro Rectángulo: " + r.calcularPerimetro());
        System.out.println("Perímetro Triángulo Rectángulo: " + tr.calcularPerimetro());
        System.out.println("Perímetro Hexágono: " + h.calcularPerimetro());
    }
}

