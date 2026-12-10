# Prueba práctica de Java - Nivel básico

## Cómo compilar y ejecutar

### Desde Apache NetBeans
1. Abrir el proyecto `Ejercicios` en Apache NetBeans.
2. Ir a `Source Packages` → `com.mycompany.ejercicios` → `Ejercicios.java`.
3. Ejecutar el archivo con `Shift + F6` (o clic derecho → **Run File**).

### Desde la terminal (con Maven)
```bash
mvn compile exec:java -Dexec.mainClass="com.mycompany.ejercicios.Ejercicios"
```

---

## Estado de avance

### Parte 1: Ejercicios de lógica (`Ejercicios.java`)
- [x] **1.1 Estadísticas de un arreglo:** calcula el mayor, menor, promedio con dos decimales y cantidad de números pares sin usar streams ni `Arrays.sort`.
- [x] **1.2 Palíndromo:** método `esPalindromo(String texto)` que valida si una frase se lee igual al derecho y al revés ignorando mayúsculas y espacios.
- [x] **1.3 Contador de palabras:** método `contarPalabras(String frace)` que devuelve un `Map<String, Integer>` con la frecuencia de cada palabra sin distinguir mayúsculas de minúsculas.
- [ ] **1.4 Eliminar duplicados:** pendiente.
- [ ] **1.5 Validar contraseña:** pendiente.

### Parte 2: Mini proyecto - Inventario de una tienda
- [ ] Pendiente por iniciar.

### Parte 3: Opcional
- [ ] Pendiente por definir según el tiempo disponible.

---

## Colecciones utilizadas y justificación
- **1.1 y 1.2:** se utilizaron arreglos nativos (`int[]`) y `String` con ciclos `for` al tratarse de datos de tamaño fijo.
- **1.3:** se utilizó `Map<String, Integer>` implementado con `LinkedHashMap` porque permite asociar cada palabra única (clave) con su cantidad de apariciones (valor) y, a diferencia de `HashMap`, conserva el orden en que las palabras aparecen por primera vez.
- *(Se actualizará esta sección al avanzar al 1.4 y a la Parte 2).*

---

## Dificultades encontradas
- Primer acercamiento a la sintaxis de Java: declaración de arreglos (`int[]`), uso de ciclos `for`, anidación de llaves `{ }`, formateo de decimales con `printf`, diferencia entre `void` y `return`, y uso de `Map` (`containsKey`, `get`, `put`).