package com.eddy.main;

import java.util.Scanner;

public class MétododeOrdenamiento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Pedir la cantidad de elementos
        System.out.print("¿Cuántos números deseas ingresar? ");
        int cantidad = sc.nextInt();

        int[] numeros = new int[cantidad];

        // 2. Llenar el arreglo
        System.out.println("Ingresa los " + cantidad + " números:");
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // 3. Mostrar el arreglo original
        System.out.print("\nArreglo original: ");
        for (int i = 0; i < cantidad; i++) {
            System.out.print(numeros[i] + " ");
        }

        // 4. Método de ordenamiento Burbuja - Ascendente
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - 1 - i; j++) {
                // Si el actual es mayor que el siguiente, los intercambiamos
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }

        // 5. Mostrar el arreglo ordenado
        System.out.print("\nArreglo ordenado (ascendente): ");
        for (int i = 0; i < cantidad; i++) {
            System.out.print(numeros[i] + " ");
        }

        sc.close();
    }
}

