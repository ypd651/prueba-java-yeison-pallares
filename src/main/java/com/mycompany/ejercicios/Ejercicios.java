/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicios;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * Ejercicios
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
    
}
