package com.java.academy.unidad1;

import java.util.ArrayList;
import java.util.List;

public class GenericLab02 {

    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Java");

        String nombre = nombres.get(0);

        System.out.println(nombre);
        
        List<String> nombres2 = new ArrayList<>();

        nombres2.add("Java");

        List lista = nombres2;

        lista.add(100);

        String nombre3 = nombres.get(1);

        System.out.println(nombre3);
    }
}