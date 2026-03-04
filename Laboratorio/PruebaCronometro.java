package Laboratorio;

import java.util.Random;

public class PruebaCronometro {

    public static void main(String[] args) {
        Cronometro cr = new Cronometro();
        
        Random rand = new Random();
        int min = 1;
        int max = 100000;
        int[] arr = new int[100000];
        
        // 1. Llenado del arreglo
        for (int i = 0; i < 100000; i++) {
            int randomNum = rand.nextInt((max - min) + 1) + min;
            arr[i] = randomNum;
        }

        // 2. Mostrar primeros 100 antes (Corregido el índice j y el límite)
        System.out.println("Antes de ordenar:");
        for (int j = 0; j < 100; j++) {
            System.out.println(arr[j]);
        }

        int n = arr.length;
        
        // 3. MEDICIÓN: Inicia justo antes de la lógica de ordenación
        cr.inicia();

        // Algoritmo de Selección (Corregido cierre de llaves)
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int tem = arr[minIndex];  
            arr[minIndex] = arr[i];
            arr[i] = tem;         
        }
        
        // 4. MEDICIÓN: Detener inmediatamente después de terminar el algoritmo
        cr.detener();

        // 5. Mostrar resultados
        System.out.println("Después de ordenar:");
        for (int j = 0; j < 100; j++) { 
            System.out.println(arr[j]);
        }
    
        // Corregido: Concatenación con '+' y nombre del método exacto
        System.out.println("lapso de tiempo: " + cr.lapsoDeTiempo() + " milisegundos");
    }
}