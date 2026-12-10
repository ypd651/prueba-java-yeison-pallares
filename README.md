# Prueba práctica de Java - Nivel básico

## Requisitos y versión de Java
- Java 25 (OpenJDK 25.0.3 - Eclipse Temurin)
- Apache NetBeans / Maven

## Cómo compilar y ejecutar

Desde NetBeans:
1. Abrir el proyecto `Ejercicios`.
2. Abrir `src/main/java/com/mycompany/ejercicios/Ejercicios.java`.
3. Ejecutar con `Shift + F6` (Run File).

Desde la terminal (en la raíz del proyecto):
```bash
mvn compile exec:java -Dexec.mainClass="com.mycompany.ejercicios.Ejercicios"
```

## Partes completadas

### Parte 1 - Ejercicios de lógica (`Ejercicios.java`)
- 1.1 Estadísticas de un arreglo: completado (mayor, menor, promedio y cantidad de pares sin usar streams ni `Arrays.sort`).
- 1.2 Palíndromo: completado (`esPalindromo` ignorando espacios y mayúsculas).
- 1.3 Contador de palabras: completado (`contarPalabras` devolviendo un `Map<String, Integer>`).
- 1.4 Eliminar duplicados: completado (`eliminarDuplicados` conservando el orden original).
- 1.5 Validar contraseña: completado (`validarContrasena` indicando qué regla no cumple).

### Parte 2 - Inventario de una tienda
- 2.1 Modelo: iniciado con `Categoria` y `Producto` en `com.campuslands.tienda.model`.
- Pendiente por terminar: `DetalleVenta`, `Venta`, excepciones propias, servicios y menú de consola.

### Parte 3 - Opcional
- Pendiente.

## Colecciones utilizadas y por qué
- `int[]`: en los ejercicios 1.1 y 1.4 porque el enunciado trabaja con arreglos de tamaño fijo.
- `LinkedHashMap<String, Integer>`: en el 1.3 para guardar cada palabra sin repetir y con su conteo, manteniendo el orden en que aparecen en la frase (a diferencia de `HashMap`).
- `ArrayList<Integer>` y `ArrayList<String>`: en el 1.4 y 1.5 porque antes de recorrer los datos no se sabe cuántos elementos únicos o cuántos errores de validación van a quedar.

## Dificultades encontradas
- Recordar el uso correcto de las llaves `{ }` para cerrar ciclos `for`, condicionales `if` y métodos separados dentro de la clase.
- Diferenciar entre el índice (`i`) y el valor guardado en el arreglo (`numeros[i]`), y entre métodos `void` y métodos que devuelven un valor con `return`.
- Formatear decimales con `printf` y manejar `Map` (`containsKey`, `get`, `put`) por primera vez.
- Configurar la estructura de paquetes y clases para la Parte 2 en NetBeans.