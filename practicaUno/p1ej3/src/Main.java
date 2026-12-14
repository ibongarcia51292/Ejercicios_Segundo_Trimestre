// --- ENUNCIADO EJ 3 ---
//  Crea un array de caracteres que contenga las letras de la "A" a la "Z" (mayúsculas).
//  Después, ve pidiendo posiciones del array por teclado y si la posición es correcta, se añadirá el carácter
//  a una cadena que se mostrara al final, se dejará de insertar cuando se introduzca un -1.
//  Por ejemplo, si escribo los siguientes números
//  0 //Añadirá la "A"
//  5 //Añadirá la "F"
//  25 //Añadirá la "Z"
//  50 //Error, inserte otro número
//  -1 //fin
//  Cadena resultante: AFZ

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char[] abecedario = crearAbecedario();
        String resultado = construirCadena(abecedario);
        System.out.println("Resultado: " + resultado);
    }

    public static char[] crearAbecedario() {
        char[] letras = new char[26];
        for (int i = 0; i < letras.length; i++) {
            letras[i] = (char) ('A' + i);
        }
        return letras;
    }

    public static String construirCadena(char[] letras) {
        StringBuilder sb = new StringBuilder();
        int posicion = 0;

        while (true) {
            try {
                System.out.print("Introduce una posición (0-" + (letras.length - 1) + ") o -1 para terminar: ");
                posicion = sc.nextInt();
                sc.nextLine();

                if (posicion == -1) {
                    break;
                }

                if (posicion >= 0 && posicion < letras.length) {
                    sb.append(letras[posicion]);
                    System.out.println("Añadida la '" + letras[posicion] + "'");
                } else {
                    System.out.println("Error, inserte otro número");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error, introduce un número entero válido.");
                sc.nextLine();
            }
        }
        return sb.toString();
    }
}