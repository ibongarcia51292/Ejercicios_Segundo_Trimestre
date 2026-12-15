// --- ENUNCIADO EJ 4 ---
//  Desarrolla un programa que solicite al usuario un mes en letra y que compruebe que es correcto.

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static String[] mesesValidos = {
            "enero", "febrero", "marzo", "abril", "mayo", "junio",
            "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"
    };

    public static void main(String[] args) {
        System.out.print("Introduce un mes en letra: ");
        String entrada = sc.nextLine().trim().toLowerCase();

        if (MesValido(entrada)) {
            System.out.println("El mes '" + entrada + "' es correcto.");
        } else {
            System.out.println("El mes introducido NO es correcto.");
        }
    }

    public static boolean MesValido(String mes) {
        for (String m : mesesValidos) {
            if (m.equals(mes)) {
                return true;
            }
        }
        return false;
    }
}