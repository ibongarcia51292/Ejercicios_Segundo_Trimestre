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
import java.util.Scanner;

public class Main {
    public static Deque<String> pilaLibros = new ArrayDeque<>();
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        char opcion = ' ';
        do {
            System.out.println("\n--- MENÚ BIBLIOTECA ---");
            System.out.println("a) Añadir un libro a la pila");
            System.out.println("b) Consultar el libro en la parte superior");
            System.out.println("c) Retirar el libro en la parte superior");
            System.out.println("d) Mostrar todos los libros en la pila");
            System.out.println("e) Verificar si la pila está vacía");
            System.out.println("f) Salir del programa");
            System.out.print("Elige una opción: ");

            String entrada = sc.nextLine().trim().toLowerCase();
            opcion = entrada.isEmpty() ? ' ' : entrada.charAt(0);

            switch (opcion) {
                case 'a' -> anadirLibro();
                case 'b' -> consultarLibro();
                case 'c' -> retirarLibro();
                case 'd' -> mostrarLibros();
                case 'e' -> verificarPila();
                case 'f' -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 'f');
    }

    public static void anadirLibro() {
        System.out.print("Título del libro: ");
        String titulo = sc.nextLine().trim();
        if (titulo.isEmpty()) {
            System.out.println("El título no puede estar vacío.");
            return;
        }
        pilaLibros.addFirst(titulo);
        System.out.println("Libro añadido en la parte superior.");
    }

    public static void consultarLibro() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía.");
            return;
        }
        System.out.println("Libro en la parte superior: " + pilaLibros.peekFirst());
    }

    public static void retirarLibro() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía, no hay libros que retirar.");
            return;
        }
        String retirado = pilaLibros.removeFirst();
        System.out.println("Libro retirado: " + retirado);
    }

    public static void mostrarLibros() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía.");
            return;
        }
        System.out.println("--- LIBROS (DEL MÁS RECIENTE AL MÁS ANTIGUO) ---");
        for (String libro : pilaLibros) {
            System.out.println("- " + libro);
        }
    }

    public static void verificarPila() {
        if (pilaLibros.isEmpty()) {
            System.out.println("La pila está vacía.");
        } else {
            System.out.println("La pila NO está vacía. Hay " + pilaLibros.size() + " libro(s).");
        }
    }
}