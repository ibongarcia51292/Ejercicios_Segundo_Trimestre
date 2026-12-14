// --- ENUNCIADO EJ 7 ---
//  Crea una matriz de cuatro filas y cuatro columnas de números enteros que inicialmente está vacía,
//  nos piden hacer un menu con estas opciones:
//  Rellenar toda la matriz de números, debes pedírselos al usuario.
//  Suma de una fila que se pedirá al usuario (controlar que elija una correcta).
//  Suma de una columna que se pedirá al usuario (controlar que elija una correcta).
//  Sumar la diagonal principal
//  Sumar la diagonal inversa
//  La media de todos los valores de la matriz.
//  Salir.
//  Hasta que no se haga la primera opción, el resto de opciones no se deberán de ejecutar, simplemente mostrar un
//  mensaje donde diga que deben rellenar la matriz.

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static int[][] matriz = new int[4][4];
    public static boolean rellenada = false;

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        int opcion = 0;
        do {
            System.out.println("\n--- MENÚ MATRIZ 4x4 ---");
            System.out.println("1. Rellenar toda la matriz");
            System.out.println("2. Suma de una fila");
            System.out.println("3. Suma de una columna");
            System.out.println("4. Sumar la diagonal principal");
            System.out.println("5. Sumar la diagonal inversa");
            System.out.println("6. Media de todos los valores");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = sc.nextInt();
                sc.nextLine();

                if (opcion != 1 && opcion != 7 && !rellenada) {
                    System.out.println("Primero debes rellenar la matriz (opción 1).");
                    continue;
                }

                switch (opcion) {
                    case 1 -> rellenarMatriz();
                    case 2 -> sumarFila();
                    case 3 -> sumarColumna();
                    case 4 -> sumarDiagonalPrincipal();
                    case 5 -> sumarDiagonalInversa();
                    case 6 -> calcularMedia();
                    case 7 -> System.out.println("Saliendo del programa...");
                    default -> System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número del 1 al 7.");
                sc.nextLine();
            }
        } while (opcion != 7);
    }

    public static void rellenarMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                while (true) {
                    try {
                        System.out.print("Valor para [" + i + "][" + j + "]: ");
                        matriz[i][j] = sc.nextInt();
                        sc.nextLine();
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Introduce un número entero.");
                        sc.nextLine();
                    }
                }
            }
        }
        rellenada = true;
        System.out.println("Matriz rellenada correctamente.");
    }

    public static void sumarFila() {
        int fila = pedirIndice("fila", matriz.length);
        int suma = 0;
        for (int j = 0; j < matriz[fila].length; j++) {
            suma += matriz[fila][j];
        }
        System.out.println("Suma de la fila " + fila + ": " + suma);
    }

    public static void sumarColumna() {
        int col = pedirIndice("columna", matriz[0].length);
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i][col];
        }
        System.out.println("Suma de la columna " + col + ": " + suma);
    }

    public static int pedirIndice(String nombre, int limite) {
        while (true) {
            try {
                System.out.print("Introduce la " + nombre + " (0-" + (limite - 1) + "): ");
                int idx = sc.nextInt();
                sc.nextLine();
                if (idx >= 0 && idx < limite) {
                    return idx;
                }
                System.out.println("Índice fuera de rango.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número entero.");
                sc.nextLine();
            }
        }
    }

    public static void sumarDiagonalPrincipal() {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i][i];
        }
        System.out.println("Suma de la diagonal principal: " + suma);
    }

    public static void sumarDiagonalInversa() {
        int suma = 0;
        int n = matriz.length;
        for (int i = 0; i < n; i++) {
            suma += matriz[i][n - 1 - i];
        }
        System.out.println("Suma de la diagonal inversa: " + suma);
    }

    public static void calcularMedia() {
        int suma = 0;
        int totalElementos = 0;
        for (int[] fila : matriz) {
            for (int valor : fila) {
                suma += valor;
                totalElementos++;
            }
        }
        double media = (double) suma / totalElementos;
        System.out.println("Media de todos los valores: " + media);
    }
}