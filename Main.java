import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // ── 1. Crear el diccionario Español → Inglés con HashMap ──────────
        HashMap<String, String> diccionario = new HashMap<>();

        diccionario.put("perro",       "dog");
        diccionario.put("gato",        "cat");
        diccionario.put("casa",        "house");
        diccionario.put("árbol",       "tree");
        diccionario.put("agua",        "water");
        diccionario.put("sol",         "sun");
        diccionario.put("luna",        "moon");
        diccionario.put("libro",       "book");
        diccionario.put("mesa",        "table");
        diccionario.put("silla",       "chair");
        diccionario.put("ventana",     "window");
        diccionario.put("puerta",      "door");
        diccionario.put("coche",       "car");
        diccionario.put("teléfono",    "phone");
        diccionario.put("computadora", "computer");
        diccionario.put("amigo",       "friend");
        diccionario.put("ciudad",      "city");
        diccionario.put("trabajo",     "work");
        diccionario.put("tiempo",      "time");
        diccionario.put("escuela",     "school");

        // ── 2. Escoger 5 palabras al azar ─────────────────────────────────
        List<String> palabras = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabras);
        List<String> seleccionadas = palabras.subList(0, 5);

        // ── 3. Pedir al usuario las traducciones ──────────────────────────
        Scanner scanner = new Scanner(System.in);
        int correctas   = 0;
        int incorrectas = 0;

        System.out.println("===========================================");
        System.out.println("   DICCIONARIO ESPAÑOL - INGLÉS 📖");
        System.out.println("===========================================");
        System.out.println("Traduce las siguientes 5 palabras al inglés");
        System.out.println("-------------------------------------------\n");

        for (int i = 0; i < seleccionadas.size(); i++) {
            String palabraEspanol = seleccionadas.get(i);
            String respuestaCorrecta = diccionario.get(palabraEspanol);

            System.out.print((i + 1) + ". ¿Cómo se dice \"" + palabraEspanol + "\" en inglés? ");
            String respuestaUsuario = scanner.nextLine().trim().toLowerCase();

            // ── 4. Verificar si la respuesta es correcta ──────────────────
            if (respuestaUsuario.equals(respuestaCorrecta)) {
                System.out.println("   ✔ ¡Correcto!\n");
                correctas++;
            } else {
                System.out.println("   ✘ Incorrecto. La respuesta era: \"" + respuestaCorrecta + "\"\n");
                incorrectas++;
            }
        }

        // ── 5. Mostrar el resultado final ─────────────────────────────────
        scanner.close();

        System.out.println("===========================================");
        System.out.println("   RESULTADOS FINALES");
        System.out.println("===========================================");
        System.out.println("✔ Correctas:   " + correctas);
        System.out.println("✘ Incorrectas: " + incorrectas);
        System.out.println("-------------------------------------------");

        if (correctas == 5) {
            System.out.println("🏆 ¡Perfecto! ¡Acertaste todas!");
        } else if (correctas >= 3) {
            System.out.println("👍 ¡Buen trabajo! Sigue practicando.");
        } else {
            System.out.println("📚 Sigue estudiando, ¡tú puedes!");
        }

        System.out.println("===========================================");
    }
}
