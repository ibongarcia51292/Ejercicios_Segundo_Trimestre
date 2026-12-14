// --- ENUNCIADO EJ 1 ---
//  Crear conjuntos para guardar los datos (nombre) de los jugadores que hay disponibles en el mercado de invierno.
//  Se desea agruparlos según roles (porteros, defensas, delanteros y centrocampistas).
//  En cada conjunto se quieren llevar a cabo altas, bajas y modificaciones.

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Set<String> porteros = new HashSet<>();
    public static Set<String> defensas = new HashSet<>();
    public static Set<String> centrocampistas = new HashSet<>();
    public static Set<String> delanteros = new HashSet<>();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        char opcion = ' ';
        do {
            System.out.println("\n--- MERCADO DE INVIERNO ---");
            System.out.println("a) Alta de jugador");
            System.out.println("b) Baja de jugador");
            System.out.println("c) Modificar jugador");
            System.out.println("d) Mostrar jugadores por rol");
            System.out.println("e) Salir");
            System.out.print("Elige una opción: ");

            String entrada = sc.nextLine().trim().toLowerCase();
            opcion = entrada.isEmpty() ? ' ' : entrada.charAt(0);

            switch (opcion) {
                case 'a' -> altaJugador();
                case 'b' -> bajaJugador();
                case 'c' -> modificarJugador();
                case 'd' -> mostrarConjuntos();
                case 'e' -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 'e');
    }

    public static Set<String> elegirConjunto() {
        while (true) {
            System.out.println("Rol (1: Porteros, 2: Defensas, 3: Centrocampistas, 4: Delanteros): ");
            String rol = sc.nextLine().trim();
            switch (rol) {
                case "1" -> { return porteros; }
                case "2" -> { return defensas; }
                case "3" -> { return centrocampistas; }
                case "4" -> { return delanteros; }
                default -> System.out.println("Rol no válido, elige entre 1 y 4.");
            }
        }
    }

    public static void altaJugador() {
        Set<String> conjunto = elegirConjunto();
        System.out.print("Nombre del jugador: ");
        String nombre = sc.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        if (conjunto.add(nombre)) {
            System.out.println("Jugador añadido correctamente.");
        } else {
            System.out.println("Ese jugador ya existe en este rol.");
        }
    }

    public static void bajaJugador() {
        Set<String> conjunto = elegirConjunto();
        System.out.print("Nombre del jugador a dar de baja: ");
        String nombre = sc.nextLine().trim();
        if (conjunto.remove(nombre)) {
            System.out.println("Jugador eliminado.");
        } else {
            System.out.println("No se ha encontrado ese jugador en el rol.");
        }
    }

    public static void modificarJugador() {
        Set<String> conjunto = elegirConjunto();
        System.out.print("Nombre actual del jugador: ");
        String actual = sc.nextLine().trim();
        if (!conjunto.contains(actual)) {
            System.out.println("No se ha encontrado ese jugador.");
            return;
        }
        System.out.print("Nuevo nombre: ");
        String nuevo = sc.nextLine().trim();
        if (nuevo.isEmpty()) {
            System.out.println("El nuevo nombre no puede estar vacío.");
            return;
        }
        conjunto.remove(actual);
        conjunto.add(nuevo);
        System.out.println("Jugador actualizado.");
    }

    public static void mostrarConjuntos() {
        System.out.println("Porteros: " + porteros);
        System.out.println("Defensas: " + defensas);
        System.out.println("Centrocampistas: " + centrocampistas);
        System.out.println("Delanteros: " + delanteros);
    }
}