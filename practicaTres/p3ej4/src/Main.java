// --- ENUNCIADO EJ 4 ---
//  Guarda en contactos el nombre y el número de teléfono (map) de los compañeros de clase.
//  Luego muestra un menú con las siguientes opciones:
//1.- Añadir un nuevo número.
//2.- Borrar un número.
//3.- Buscar un número.
//4.- Borrar por nombre.
//5.- Buscar por nombre.
//6.- Salir.

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Map<Integer, String> agenda = new HashMap<>();
    public static void main(String[] args) {

    }

    public static void menu() {
        int opcion = 0;
        do {
            try {
                System.out.println("\n--- MENÚ TELÉFONO ---\n");
                System.out.println("1) Añadir un nuevo número.");
                System.out.println("2) Borrar un número.");
                System.out.println("3) Buscar un número.");
                System.out.println("4) Borrar por nombre.");
                System.out.println("5) Buscar por nombre.");
                System.out.println("6) Salir del programa.\n");
                System.out.println("Elige una opción: ");

                opcion = sc.nextInt();
                if (opcion < 1 || opcion > 6) {
                    System.out.println("Opción no válida. Introduce un número del 1 al 6:");
                    continue;
                }

                switch (opcion) {
                    case 1 -> anadirNum();
                    case 2 -> borrarNum();
                    case 3 -> buscarNum();
                    case 4 -> borrarPorNombre();
                    case 5 -> buscarPorNombre();
                    case 6 -> System.out.println("Finalizando programa...");
                    default -> System.out.println("Opción no válida. Introduce un número del 1 al 6.");
                }
            } catch (Exception e) {
                System.out.println("Introduce un número del 1 al 6:");
            }
        } while (opcion != '6');
    }

    public static void anadirNum(){}
    public static void borrarNum(){}
    public static void buscarNum(){}
    public static void borrarPorNombre(){}
    public static void buscarPorNombre(){}

}