// --- ENUNCIADO EJ 2 ---
//  Crea un array para almacenar números enteros generados aleatoriamente.
//  El número de números a generar, lo solicitaremos como dato de entrada.
//  Muestra por pantalla el valor de cada posición y la suma de todos los valores.

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int tamano = solicitarNum();
        int[] numerosAleatorios = new int[tamano];
        numerosAleatorios = rellenarArray(numerosAleatorios);
        mostrarYSumar(numerosAleatorios);
    }

    public static int solicitarNum() {
        int num = 0;
        boolean valido = false;

        do {
            try {
                System.out.println("¿De qué tamaño quieres el array (1-100)?");
                System.out.print("Introduce un número: ");
                num = sc.nextInt();
                sc.nextLine();

                if (num < 1 || num > 100) {
                    System.out.println("Error, introduce un valor entre 1 y 100.");
                } else {
                    System.out.println("Valor añadido correctamente.");
                    valido = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error, debes introducir un número entero.");
                sc.nextLine();
            }
        } while (!valido);

        return num;
    }

    public static int[] rellenarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 100) + 1;
        }
        return array;
    }

    public static void mostrarYSumar(int[] array) {
        int suma = 0;
        System.out.println("\n--- Valores del array ---");

        for (int i = 0; i < array.length; i++) {
            System.out.println("Posición [" + i + "]: " + array[i]);
            suma += array[i];
        }

        System.out.println("\nSuma total de los valores: " + suma);
    }
}