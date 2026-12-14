# Ejercicios de Entrada de Datos con Scanner en Java

Proyecto de consola de **nivel inicial** para practicar la lectura de datos introducidos por teclado usando `java.util.Scanner`, la conversión de texto a números y el uso de condicionales sencillos.

## Estructura del proyecto

```text
scanner-java/
├── .gitignore
├── README.md
└── src/
    └── ejercicios/
        └── EjerciciosScanner.java
```

El código que debes completar está en [EjerciciosScanner.java](src/ejercicios/EjerciciosScanner.java), dentro de los métodos `exercise1(Scanner scanner)` y `exercise2(Scanner scanner)` (busca los comentarios `// TODO`). Recuerda escribir los nombres de variables y métodos en inglés.

El método `main` ya crea un único `Scanner` dentro de un `try` con recursos y se lo pasa a ambos ejercicios para que no tengas que abrir ni cerrar varios `Scanner` sobre `System.in`.

## Cómo compilar y ejecutar

Necesitas un **JDK 8 o posterior** con `javac` y `java` disponibles.

Desde la carpeta `scanner-java`, crea la carpeta de salida la primera vez (`mkdir out`) y luego compila y ejecuta:

```shell
javac -encoding UTF-8 -d out -sourcepath src src/ejercicios/EjerciciosScanner.java
java -cp out ejercicios.EjerciciosScanner
```

> Si usas IntelliJ IDEA o VS Code, abre esta carpeta, marca `src` como carpeta de código fuente (*Sources Root*) si el editor lo pide y pulsa **Run** en `EjerciciosScanner.main`.

## Ejercicios

### Ejercicio 1: Ficha de presentación

**Qué practicas:** leer texto con `scanner.nextLine()`, convertir texto a entero con `Integer.parseInt()` y combinar variables en un mensaje.

**Pasos:**
1. Pide al usuario su nombre (`String name`) y léelo con `scanner.nextLine().trim()`.
2. Pide al usuario su ciudad (`String city`) y léela con `scanner.nextLine().trim()`.
3. Pide al usuario su edad (`int age`) leyendo la línea con `scanner.nextLine().trim()` y convirtiéndola con `Integer.parseInt(...)`.
4. Calcula `nextYearAge = age + 1` y muestra el saludo final.

**Ejemplo de interacción:**

```text
=== Ejercicio 1: Ficha de presentación ===
Escribe tu nombre: Lucía
Escribe tu ciudad: Madrid
Escribe tu edad: 20
Hola, Lucía. Vives en Madrid y el año que viene tendrás 21 años.
```

### Ejercicio 2: Calculadora de compra

**Qué practicas:** leer `String`, `double` e `int` desde consola, operar con decimales y aplicar una condición `if / else`.

**Pasos:**
1. Pide el nombre de un producto (`String product`).
2. Pide el precio unitario (`double price`) convirtiendo la entrada con `Double.parseDouble(scanner.nextLine().trim())`.
3. Pide la cantidad de unidades (`int quantity`) convirtiendo la entrada con `Integer.parseInt(scanner.nextLine().trim())`.
4. Calcula `total = price * quantity` y muéstralo junto al nombre del producto.
5. Usa un `if / else`:
   - Si `total >= 20.0`, muestra `"¡Tienes envío gratis!"`.
   - Si no, muestra `"Gastos de envío: 3.50 €"`.

**Ejemplo de interacción:**

```text
=== Ejercicio 2: Calculadora de compra ===
Nombre del producto: Cuaderno
Precio unitario (usa punto para decimales, ej. 4.50): 4.50
Cantidad de unidades: 3
Producto: Cuaderno
Total a pagar: 13.5 €
Gastos de envío: 3.50 €
```

## Pistas y errores frecuentes

- **Evita mezclar `nextInt()` y `nextLine()`:** `nextInt()` deja pendiente el salto de línea al pulsar Intro, haciendo que el siguiente `nextLine()` lea una cadena vacía. Leer siempre con `nextLine()` y convertir con `Integer.parseInt(...)` o `Double.parseDouble(...)` evita ese problema.
- **Decimales con punto:** `Double.parseDouble()` espera punto decimal (`4.50`), no coma (`4,50`).
- **No cierres `scanner` dentro de `exercise1`:** ambos ejercicios comparten el mismo `Scanner`, que ya se cierra automáticamente al terminar `main`.
