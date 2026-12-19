package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {
    public static void main(String[] args) {
        Figura cuadrado = new Cuadrado("Cuadrado", "Rojo", 5);
        Figura triangulo = new Triangulo("Triangulo", "Verde", 4, 6);

        System.out.println(cuadrado);
        System.out.println(triangulo);
    }
}

