// --- ENUNCIADO EJ 3 ---
//  Crea un programa en Java que permita gestionar una pila de libros en una biblioteca utilizando la clase Deque.
//  El programa debe ofrecer un menu con las siguientes opciones:
//  a) Añadir un libro a la pila: Solicitar al usuario el título del libro y colocarlo en la parte superior de la pila.
//  b) Consultar el libro en la parte superior: Mostrar el título del libro que está en la parte superior sin eliminarlo.
//  c) Retirar el libro en la parte superior: Eliminar el libro de la parte superior de la pila y mostrar su título.
//  d) Mostrar todos los libros en la pila: Listar todos los libros, desde el más reciente hasta el más antiguo. ´
//  e) Verificar si la pila está vacía: Informar al usuario si no hay libros en la pila.
//  f) Salir del programa.

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Scanner;

public class Main {
    public static Deque<String> pilaLibros = new ArrayDeque<>();
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        char opcion = 0;
        do {
            try {
                System.out.println("\n--- MENÚ BIBLIOTECA ---\n");
                System.out.println("a) Añadir un libro a la pila");
                System.out.println("b) Consultar libro en la parte superior");
                System.out.println("c) Retirar libro en la parte superior");
                System.out.println("d) Mostrar todos los libros en la pila");
                System.out.println("e) Verificar si la pila está vacía");
                System.out.println("f) Salir del programa\n");
                System.out.println("Elige una opción: ");

                String entrada = sc.nextLine().trim();
                if (entrada.isEmpty()) {
                    System.out.println("No has introducido ninguna opción. Introduce una letra de la 'a' a la 'f':");
                    continue;
                }

                opcion = Character.toLowerCase(entrada.charAt(0));

                switch (opcion) {
                    case 'a' -> anadirLibro();
                    case 'b' -> consultarLibro();
                    case 'c' -> retirarLibro();
                    case 'd' -> mostrarLibros();
                    case 'e' -> verificarPila();
                    case 'f' -> System.out.println("Finalizando programa...");
                    default -> System.out.println("Opción no válida. Introduce una letra de la 'a' a la 'f'.");
                }
            } catch (Exception e) {
                System.out.println("Introduce una letra de la 'a' a la 'f':");
            }
        } while (opcion != 'f');
    }

    public static void anadirLibro() {
        System.out.println("Introduce el título del libro:");
        String nombreLibro = sc.nextLine().trim();

        if (nombreLibro.isEmpty()) {
            System.out.println("Error: El título no puede estar vacío.");
            return;
        }

        pilaLibros.addLast(nombreLibro);
        System.out.println("El libro ha sido añadido con éxito.");
    }

    public static void consultarLibro() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía, no hay ningún libro en la parte superior.");
            return;
        }

        String ultimo = pilaLibros.getLast();
        System.out.println("El libro en la parte superior es: " + ultimo);
    }

    public static void retirarLibro() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía, no se puede retirar ningún libro.");
            return;
        }

        String ultimo = pilaLibros.removeLast();
        System.out.println("Has retirado el libro de la parte superior: " + ultimo);
    }

    public static void mostrarLibros() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía, no hay libros que mostrar.");
            return;
        }

        System.out.println("Mostrando todos los libros (del más reciente al más antiguo):\n");
        Iterator<String> it = pilaLibros.descendingIterator();
        while (it.hasNext()) {
            System.out.println("- " + it.next());
        }
    }

    public static void verificarPila() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila de libros está vacía.");
        } else {
            System.out.println("Hay " + pilaLibros.size() + " libro(s) en la pila.");
        }
    }
}