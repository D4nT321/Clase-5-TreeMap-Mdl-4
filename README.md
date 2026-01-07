
TreeMap<Integer, String> puntajes = new TreeMap<>();
TreeMap es un mapa ordenado automáticamente

Ordena por la CLAVE (key), no por el valor

En tu caso:

Clave (Integer) → puntaje

Valor (String) → nombre

Ejemplo:

puntajes.put(3, "Ana");


Significa:

Puntaje: 3
Nombre: Ana

📌 Cómo queda el mapa internamente (ordenado SOLO por clave)

Aunque tú los agregas desordenados, el TreeMap los guarda así:

Clave (puntaje)	Valor (nombre)
1	Juan
2	Luis
3	Ana
4	Carlos
5	Maria

👉 Siempre ascendente por defecto


* 2️⃣ Por qué tu for NO es la mejor forma

Tu código:

for (int i = puntajes.size(); i > 0; i--) {
    System.out.println(puntajes.get(i));
}

Problemas:

❌ Asumes que las claves son 1,2,3,4,5

❌ Si las claves fueran 10, 20, 50, fallaría

❌ No imprimes el puntaje, solo el nombre

👉 Funciona solo “de casualidad” en este ejemplo


3️⃣ OPCIÓN 1 (RECOMENDADA)
👉 Usar descendingMap() (forma correcta y limpia)

    // descendingMap() devuelve una vista del mapa en orden DESCENDENTE por clave
        Map<Integer, String> descendente = puntajes.descendingMap();

        // Recorremos el mapa descendente
        for (Map.Entry<Integer, String> entrada : descendente.entrySet()) {

            // entrada.getValue() -> nombre
            // entrada.getKey()   -> puntaje
            System.out.println(entrada.getValue() + " - " + entrada.getKey());
        }


6️⃣ Comparación rápida de las opciones
Opción	Recomendada	Por qué
descendingMap()	✅✅✅	Clara, segura, profesional
entrySet() ascendente	✅	Simple
descendingKeySet()	✅	Didáctica
for con números	❌	Mala práctica


7️⃣ Concepto CLAVE que debes recordar 🧠

TreeMap SIEMPRE se ordena por la CLAVE, no por el valor

Por eso:

Puntaje → debe ser la clave

Nombre → debe ser el valor

