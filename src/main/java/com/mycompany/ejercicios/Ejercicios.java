/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicios;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * Ejercici 1.1 -> 1.5
 */

public class Ejercicios {
    
    public static void main(String[] args) {
        // -- PUNTO 1.1 --
        int[] numeros = {4, 9, 2, 7, 10};
        estadisticasArreglos(numeros);
        
        // -- PUNTO 1.2 --
        String texto = "Anita Lava La Tina";
        System.out.printf("\"%s\" -> %b%n", texto, esPalindromo(texto));
        System.out.printf("\"%s\" -> %b%n", "java", esPalindromo("java"));
        
        // -- PUNTO 1.3 --
        String frace = "El perro y el gato";
        System.out.println(contarPalabras(frace));
        
        // -- PUNTO 1.4 --
        int[] duplicados = {3, 1, 3, 2, 1, 5};
        System.out.println(Arrays.toString(eliminarDuplicados(duplicados)));
        
        // -- PUNTO 1.5 --
        System.out.printf("\"%s\" -> %s%n", "campus2026", validarContrasenia("campus2026"));
        System.out.printf("\"%s\" -> %s%n", "Campus2026", validarContrasenia("Campus2026"));
    }
    
    // solucion 1.1
    public static void estadisticasArreglos(int[] numeros) {
        int mayor = numeros[0];
        int menor = numeros[0];
        double suma = 0;
        double promedio = 0;
        int pares = 0;
        
        // --Recorrer cada lista--
        for(int i=0; i<numeros.length; i++) {
            // Hallar el mayor
            if(numeros[i]>mayor){
                mayor = numeros[i];
            }
            // Hallar el menor
            if(numeros[i]<menor){
                menor = numeros[i];
            }
            // Hallar la suma
            suma += numeros[i];
            // Hallar los pares
            if(numeros[i]%2==0){
                pares++;
            }
        }
        
        // Hallar el promedio
        promedio = suma/numeros.length;
        
        // [4, 9, 2, 7, 10] → Mayor: 10 | Menor: 2 | Promedio: 6.40 | Pares: 3
        System.out.printf("%s -> Mayor: %d | Menor: %d | Promedio: %.2f | Pares: %d%n",
                          Arrays.toString(numeros), mayor, menor, promedio, pares);
    }
    
    // Solucion 1.2
    public static boolean esPalindromo(String texto){
        // Variables
        String textoLimpio = texto.replace(" ", "").toLowerCase();
        String alRevez = "";
    
        // Voltear la palabra
        for(int i=textoLimpio.length()-1; i>=0; i--){
            alRevez += textoLimpio.charAt(i);
        }
        
        return textoLimpio.equals(alRevez);
    }
    
    // Solucion 1.3
    public static Map<String, Integer> contarPalabras(String frace){
        // Contar palabras
        String[] separadas = frace.toLowerCase().split(" ");
        // Libreta de palabras
        Map<String, Integer> conteo = new LinkedHashMap<>();

        
        for(int i=0; i<separadas.length; i++){
            String palabra = separadas[i];
            // Aumentar contador de palabras
            if (conteo.containsKey(palabra)){
                int actual = conteo.get(palabra);
                conteo.put(palabra, actual + 1);
            } else {
                conteo.put(palabra, 1);
            }
        }
        
        return conteo;
    }
    
    // Solucion 1.4
    public static int[] eliminarDuplicados(int[] numeros) {
        // Generar una lista de enteros
        List<Integer> unicos = new ArrayList<>();
        
        // Evitar duplicados
        for (int i = 0; i < numeros.length; i++) {
            if (!unicos.contains(numeros[i])) {
                unicos.add(numeros[i]);
            }
        }
        
        // Lista con los numeros exactos
        int[] resultado = new int[unicos.size()];
        
        // Lista final
        for (int i = 0; i < unicos.size(); i++) {
            resultado[i] = unicos.get(i);
        }

        return resultado;
    }
        
    // Solucion 1.5
    public static String validarContrasenia(String contrasenia) {
        // Variables
        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;
        
        for (int i = 0; i < contrasenia.length(); i++) {
            // Lee la contrasenia
            char c = contrasenia.charAt(i);
            
            // Establecer segun el caso
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            }
        }
        
        // Minimo 8 caracteres
        List<String> errores = new ArrayList<>();
            if (contrasenia.length() < 8) {
                errores.add("minimo 8 caracteres");
            }
            if (!tieneMayuscula) {
                errores.add("Necesita almenos una mayuscula");
            }
            if (!tieneMinuscula) {
                errores.add("Necesita almenos una minuscula");
            }
            if (!tieneNumero) {
                errores.add("Necesita almenos un numero");
            }
            if (errores.isEmpty()) {
                return "Valida";
            }
            return "No Valida: " + String.join(", ", errores);
        }
    
}
