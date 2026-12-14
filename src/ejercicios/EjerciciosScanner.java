package ejercicios;

import java.util.Scanner;

public class EjerciciosScanner {
    public static void main(String[] args) {
        // Abrimos un único Scanner y lo compartimos con ambos ejercicios.
        try (Scanner scanner = new Scanner(System.in)) {
            exercise1(scanner);
            exercise2(scanner);
        }
    }

    /**
     * EJERCICIO 1: Ficha de presentación
     *
     * 1. Pide al usuario su nombre (String name) con scanner.nextLine().
     * 2. Pide al usuario su ciudad (String city) con scanner.nextLine().
     * 3. Pide al usuario su edad (int age).
     *    Recuerda: lee la línea con scanner.nextLine().trim() y conviértela
     *    con Integer.parseInt(...) para evitar problemas con los saltos de línea.
     * 4. Calcula nextYearAge = age + 1 y muestra un saludo con su nombre,
     *    su ciudad y los años que tendrá el año que viene.
     */
    static void exercise1(Scanner scanner) {
        System.out.println("=== Ejercicio 1: Ficha de presentación ===");

        // TODO: Escribe aquí tu código.
    }

    /**
     * EJERCICIO 2: Calculadora de compra
     *
     * 1. Pide al usuario el nombre de un producto (String product).
     * 2. Pide el precio unitario (double price) usando Double.parseDouble(scanner.nextLine().trim()).
     * 3. Pide la cantidad de unidades (int quantity) usando Integer.parseInt(scanner.nextLine().trim()).
     * 4. Calcula el total (double total = price * quantity) y muéstralo por consola.
     * 5. Si total es mayor o igual a 20.0, muestra "¡Tienes envío gratis!".
     *    Si es menor, muestra "Gastos de envío: 3.50 €".
     */
    static void exercise2(Scanner scanner) {
        System.out.println("\n=== Ejercicio 2: Calculadora de compra ===");

        // TODO: Escribe aquí tu código.
    }
}
