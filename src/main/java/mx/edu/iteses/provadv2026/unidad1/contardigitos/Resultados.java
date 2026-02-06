package mx.edu.iteses.provadv2026.unidad1.contardigitos;

public class Resultados {
    public static void main(String[] args) {
        ContarDigitos algoritmos = new ContarDigitos();
        
        System.out.println("RUEBAS DE LOS ALGORITMOS");
        
        // Prueba 1 contar digitos
        System.out.println("\n1. Contar digitos:");
        System.out.println("Iterativo  1024 tiene " + algoritmos.contarIterativo(1024) + " digitos");
        System.out.println("Recursivo  1024 tiene " + algoritmos.contarRecursivo(1024) + " digitos");
        System.out.println("Iterativo  0 tiene " + algoritmos.contarIterativo(0) + " digitos");
        System.out.println("Recursivo  0 tiene " + algoritmos.contarRecursivo(0) + " digitos");
        System.out.println("Iterativo  -123 tiene " + algoritmos.contarIterativo(-123) + " digitos");
        System.out.println("Recursivo  -123 tiene " + algoritmos.contarRecursivo(-123) + " digitos");
        
        // Prueba 2 suma de arreglo
        System.out.println("\n2. Suma de arreglo:");
        int[] array = {1, 2, 3, 4};
        System.out.println("Arreglo: {1, 2, 3, 4}");
        System.out.println("Iterativo  Suma: " + algoritmos.sumaArregloIterativo(array));
        System.out.println("Recursivo  Suma: " + algoritmos.sumaArregloRecursivo(array, 0));
        
        // Prueba 3 multiplicacion mediante sumas
        System.out.println("\n3. Multiplicacion mediante sumas:");
        System.out.println("Iterativo  3 * 4 = " + algoritmos.multiplicacionSumasIterativo(3, 4));
        System.out.println("Recursivo  3 * 4 = " + algoritmos.multiplicacionSumasRecursivo(3, 4));
    }
}