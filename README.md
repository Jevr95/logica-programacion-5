# Diccionario Español - Inglés

Ejercicio de lógica de programación 5 — Generation México

## Descripción

Programa en Java que implementa un mini diccionario Español-Inglés usando `HashMap`. Selecciona 5 palabras al azar y pone a prueba al usuario pidiéndole su traducción al inglés, mostrando al final cuántas respuestas fueron correctas e incorrectas.

## ¿Cómo ejecutarlo?

1. Clona el repositorio:
   ```bash
   git clone https://github.com/Jevr95/logica-programacion-5.git
   ```
2. Compila el archivo:
   ```bash
   javac Main.java
   ```
3. Ejecuta el programa:
   ```bash
   java Main
   ```

## Estructura del proyecto

```
logica-programacion-5/
├── Main.java    → Lógica completa del programa
└── README.md    → Documentación del proyecto
```

## ¿Cómo funciona?

El programa utiliza las siguientes estructuras y métodos de Java:

**HashMap** — almacena los pares español → inglés:
```java
HashMap<String, String> diccionario = new HashMap<>();
diccionario.put("perro", "dog");
```

**Collections.shuffle()** — mezcla la lista de palabras aleatoriamente:
```java
List<String> palabras = new ArrayList<>(diccionario.keySet());
Collections.shuffle(palabras);
```

**Scanner** — lee la respuesta del usuario desde consola:
```java
Scanner scanner = new Scanner(System.in);
String respuesta = scanner.nextLine().trim().toLowerCase();
```

## Funcionalidades

- Diccionario con 20 palabras en español con su traducción al inglés.
- Selección aleatoria de 5 palabras por partida.
- Validación de respuestas (sin distinción de mayúsculas/minúsculas).
- Muestra la respuesta correcta si el usuario falla.
- Resultado final con conteo de correctas e incorrectas.
- Mensaje motivacional según el puntaje obtenido.

## Ejemplo de ejecución

```
===========================================
   DICCIONARIO ESPAÑOL - INGLÉS 📖
===========================================
Traduce las siguientes 5 palabras al inglés
-------------------------------------------

1. ¿Cómo se dice "perro" en inglés? dog
   ¡Correcto!

2. ¿Cómo se dice "casa" en inglés? home
   Incorrecto. La respuesta era: "house"

...

===========================================
   RESULTADOS FINALES
===========================================
Correctas:   4
Incorrectas: 1
```

## Tecnologías

- Java (JDK 8+)
- `HashMap`, `ArrayList`, `Collections`, `Scanner`

## Autor

**Jevr95** — [github.com/Jevr95](https://github.com/Jevr95)
