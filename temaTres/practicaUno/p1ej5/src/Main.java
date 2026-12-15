// --- ENUNCIADO EJ 5 ---
//  Realiza un programa que cuente el número de veces que aparece cada una de las letras de
//  un texto introducido por el teclado y a continuación visualice el resultado.

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Introduce un texto:");
        String texto = sc.nextLine().toLowerCase();

        int[] conteo = contarLetras(texto);
        mostrarConteo(conteo);
    }

    public static int[] contarLetras(String texto) {
        int[] letras = new int[26];
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= 'a' && c <= 'z') {
                letras[c - 'a']++;
            }
        }
        return letras;
    }

    public static void mostrarConteo(int[] letras) {
        System.out.println("\n--- RECUENTO DE LETRAS ---");
        for (int i = 0; i < letras.length; i++) {
            if (letras[i] > 0) {
                char letra = (char) ('a' + i);
                System.out.println("Letra '" + letra + "': " + letras[i] + " vez/veces");
            }
        }
    }
}