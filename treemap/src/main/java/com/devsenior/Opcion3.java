package com.devsenior;

import java.util.TreeMap;


public class Opcion3 {

     public static void main(String[] args) {

        // Creamos un TreeMap donde:
        // Integer = puntaje
        // String = nombre
        TreeMap<Integer, String> puntajes = new TreeMap<>();

        // Agregamos los datos al mapa
        puntajes.put(30, "Juan");
        puntajes.put(50, "Ana");
        puntajes.put(10, "Luis");
        puntajes.put(9, "Maria");
        puntajes.put(4, "Carlos");

        for (Integer clave : puntajes.descendingKeySet()) {

    // clave = puntaje
    // puntajes.get(clave) = nombre
    System.out.println(puntajes.get(clave) + " - " + clave);
}


}

}
