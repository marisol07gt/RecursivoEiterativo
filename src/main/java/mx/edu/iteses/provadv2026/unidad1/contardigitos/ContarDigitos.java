/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.iteses.provadv2026.unidad1.contardigitos;

/**
 *
 * @author M. Tovar
 */
public class ContarDigitos {
    // Ejercicio 1: Contar digitos Iterativa
    public int contarIterativo(int n) {
        if (n == 0) {
            return 1;
        }
        
        int contador = 0;
        int numero = Math.abs(n);
        
        while (numero > 0) {
            numero = numero / 10;
            contador++;
        }
        return contador;
    }

    // Recursiva
    public int contarRecursivo(int n) {
        if (n == 0) {
            return 1;
        }
        
        n = Math.abs(n);
        
        if (n < 10) {
            return 1;
        }
        
        return 1 + contarRecursivo(n / 10);
    }

    // Ejercicio 2: Suma de arreglo - Version Iterativa
    public int sumaArregloIterativo(int[] array) {
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            suma += array[i];
        }
        return suma;
    }

    //Recursiva
    public int sumaArregloRecursivo(int[] array, int indice) {
        if (indice >= array.length) {
            return 0;
        }
        return array[indice] + sumaArregloRecursivo(array, indice + 1);
    }

    // Ejercicio 3: multiplicacion mediante sumas Iterativa
    public int multiplicacionSumasIterativo(int a, int b) {
        int resultado = 0;
        for (int i = 0; i < b; i++) {
            resultado += a;
        }
        return resultado;
    }

    // Recursiva
    public int multiplicacionSumasRecursivo(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a + multiplicacionSumasRecursivo(a, b - 1);
    }
}