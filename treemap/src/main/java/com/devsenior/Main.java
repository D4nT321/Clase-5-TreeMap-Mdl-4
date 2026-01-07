package com.devsenior;

import java.util.TreeMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // Creamos un TreeMap donde:
        // Integer = puntaje
        // String = nombre
        TreeMap<Integer, String> puntajes = new TreeMap<>();

        // Agregamos los datos al mapa
        puntajes.put(5, "Juan");
        puntajes.put(3, "Ana");
        puntajes.put(6, "Luis");
        puntajes.put(8, "Maria");
        puntajes.put(4, "Carlos");

        // descendingMap() devuelve una vista del mapa en orden DESCENDENTE por clave
        Map<Integer, String> descendente = puntajes.descendingMap();

        // Recorremos el mapa descendente
        for (Map.Entry<Integer, String> entrada : descendente.entrySet()) {

            // entrada.getValue() -> nombre
            // entrada.getKey()   -> puntaje
            System.out.println(entrada.getValue() + " - " + entrada.getKey());
        }
    }
}
