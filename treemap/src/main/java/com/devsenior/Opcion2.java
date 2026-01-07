package com.devsenior;

import java.util.TreeMap;
import java.util.Map;

public class Opcion2 {
    
      public static void main(String[] args) {


  // Creamos un TreeMap donde:
        // Integer = puntaje
        // String = nombre
        TreeMap<Integer, String> puntajes = new TreeMap<>();

        // Agregamos los datos al mapa
        puntajes.put(1, "Juan");
        puntajes.put(3, "Ana");
        puntajes.put(2, "Luis");
        puntajes.put(5, "Maria");
        puntajes.put(4, "Carlos");

        for (Map.Entry<Integer, String> entrada : puntajes.entrySet()) {
    System.out.println(entrada.getValue() + " - " + entrada.getKey());
}


}

}
