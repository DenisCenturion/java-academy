package com.java.academy.unidad1;

import java.util.ArrayList;

public class GenericLab01 {

    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Integer> numeros = new ArrayList<>();

        nombres.add("Java");
        numeros.add(100);

        System.out.println(nombres.getClass());
        System.out.println(numeros.getClass());

        System.out.println(
            nombres.getClass() == numeros.getClass()
        );
    }
}