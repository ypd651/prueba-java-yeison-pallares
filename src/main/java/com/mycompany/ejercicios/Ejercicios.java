/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicios;
import java.util.Arrays;

/**
 *
 * Ejercicio 1.1
 */

public class Ejercicios {
    
    public static void main(String[] args) {
        // Declaramos las variables
        int[] numeros = {4, 9, 2, 7, 10};
        estadisticasArreglos(numeros);
        
        String texto = "Anita Lava La Tina";
        System.out.println(esPalindromo(texto));
        System.out.println(esPalindromo("java"));
    }
    
    // Ejercicio 1.1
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
    
}
