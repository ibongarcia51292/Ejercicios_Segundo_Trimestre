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
    public static Deque <String> pilaLibros = new ArrayDeque<>();
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        menu();
    }
    public static void menu(){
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

                opcion = Character.toLowerCase(sc.nextLine().charAt(0));

                switch (opcion){
                    case 'a': anadirLibro();
                    case 'b': consultarLibro();
                    case 'c': retirarLibro();
                    case 'd': mostrarLibros();
                    case 'e': verificarPila();
                    case 'f': System.out.println("Finalizando programa...");
                }
            } catch (Exception e) {
                System.out.println("Introduce una letra de la 'a' a la 'f':");
            }
        } while (opcion != 'f');
    }

    public static void anadirLibro(){}
    public static void consultarLibro(){}
    public static void retirarLibro(){}
    public static void mostrarLibros(){}
    public static void verificarPila(){}
}