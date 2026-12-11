# Prueba practica de Java

Proyecto hecho en Apache NetBeans con Java 25 (OpenJDK 25.0.3).

## Como compilar y ejecutar

1. Abrir el proyecto `Ejercicios` en NetBeans.
2. Abrir el archivo `src/main/java/com/mycompany/ejercicios/Ejercicios.java`.
3. Presionar `Shift + F6` (Run File).

En terminal:
```bash
javac -d target/classes src/main/java/com/mycompany/ejercicios/Ejercicios.java
java -cp target/classes com.mycompany.ejercicios.Ejercicios
```

## Lo que hice

- **Parte 1 (Ejercicios de logica):** completa en `Ejercicios.java` (del 1.1 al 1.5).
  - 1.1 Estadisticas de un arreglo
  - 1.2 Palindromo
  - 1.3 Contador de palabras
  - 1.4 Eliminar duplicados
  - 1.5 Validar contrasena
- **Parte 2 (Tienda - avance parcial):**
  - 2.1 Modelo: hice `Categoria` y `Producto` con sus validaciones.
  - 2.2 Excepciones: cree `ProductoNoEncontradoException`, `ProductoDuplicadoException` y `StockInsuficienteException`.
  - 2.3 Servicios: hice `InventarioService` con los metodos de productos.

## Lo que me falto

- Hacer `VentaService`.
- Hacer el menu de consola con `Scanner` (2.4) y el `Main` de la tienda con los datos precargados (2.5).
- Parte 3 opcional (no me alcanzo el tiempo).

## Colecciones que use

- `int[]` en 1.1 y 1.4 porque eran arreglos de tamano fijo.
- `LinkedHashMap<String, Integer>` en 1.3 para contar cada palabra y dejarlas en orden.
- `ArrayList` en 1.4 y 1.5 porque no sabia cuantos datos iban a quedar al final.
- `LinkedHashMap<String, Producto>` en `InventarioService` para buscar por codigo mas facil usando el codigo como clave.

## Dificultades

- Me costo al principio entender las llaves `{}`, los ciclos `for` y cuando usar `return` o `void`.
- Tambien me tomo tiempo entender lo de separar en paquetes (`model`, `exception`, `service`) y por eso no alcance a terminar el menu ni las ventas.