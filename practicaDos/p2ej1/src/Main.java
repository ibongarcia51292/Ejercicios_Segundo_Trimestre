// --- ENUNCIADO EJ 1 ---
//  Crea un arraylist para guardar valores de tipo real (Float o Double)
//  que iremos introduciendo por teclado hasta finalizar (mientras quiera continuar).
//  Posteriormente, muestra un menú para que el usuario pueda realizar las siguientes operaciones:
//  a) Visualizar el valor máximo y el mínimo.
//  b) Solicitar un número y buscarlo. Muestra un mensaje indicando si lo has encontrado o no.
//  c) Solicitar un número, buscarlo y borrarlo. Si no se encuentra muestra un mensaje de error.
//  d) Convertir el arrayList en un array.
//  e) Si no está vacío, mostrar el número de elementos que contiene. ´
//  f) Insertar un nuevo elemento por el final.
//  g) Insertar un nuevo elemento en la posición que te indique el usuario.
//  h) Borrar un elemento de una posición concreta.
//  i) Calcular la suma y la media aritmética de los valores contenidos. ´
//  j) Finalizar.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static ArrayList<Double> lista = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        primerDato();
        menu();
    }

    public static void primerDato() {
        char respuesta = 's';
        do {
            try {
                System.out.print("Introduce un valor para la lista: ");
                double valor = sc.nextDouble();
                sc.nextLine();
                lista.add(valor);

                System.out.print("¿Quieres continuar? (s/n): ");
                String resp = sc.nextLine().trim().toLowerCase();
                respuesta = resp.isEmpty() ? 'n' : resp.charAt(0);
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número válido.");
                sc.nextLine();
            }
        } while (respuesta != 'n');
    }

    public static void menu() {
        char opcion = ' ';
        do {
            System.out.println("\n--- MENÚ ARRAYLIST ---");
            System.out.println("a) Visualizar valor máximo y mínimo");
            System.out.println("b) Buscar un número");
            System.out.println("c) Buscar y borrar un número");
            System.out.println("d) Convertir ArrayList en array");
            System.out.println("e) Mostrar número de elementos (si no está vacía)");
            System.out.println("f) Insertar nuevo elemento al final");
            System.out.println("g) Insertar nuevo elemento en una posición");
            System.out.println("h) Borrar elemento de una posición concreta");
            System.out.println("i) Calcular suma y media aritmética");
            System.out.println("j) Finalizar");
            System.out.print("Elige una opción: ");

            String entrada = sc.nextLine().trim().toLowerCase();
            if (entrada.isEmpty()) {
                System.out.println("Introduce una letra entre 'a' y 'j'.");
                continue;
            }
            opcion = entrada.charAt(0);

            switch (opcion) {
                case 'a' -> maxMin();
                case 'b' -> buscarNumero();
                case 'c' -> buscarYBorrar();
                case 'd' -> convertirArray();
                case 'e' -> mostrarTamanio();
                case 'f' -> insertarFinal();
                case 'g' -> insertarEnPosicion();
                case 'h' -> borrarPosicion();
                case 'i' -> sumaYMedia();
                case 'j' -> System.out.println("Finalizando programa...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 'j');
    }

    public static void maxMin() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía, no hay valores que comparar.");
            return;
        }
        double min = lista.get(0);
        double max = lista.get(0);
        for (double num : lista) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        System.out.println("El valor máximo es " + max);
        System.out.println("El valor mínimo es " + min);
    }

    public static void buscarNumero() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }
        try {
            System.out.print("Introduce un número para buscarlo en la lista: ");
            double buscarNum = sc.nextDouble();
            sc.nextLine();

            if (lista.contains(buscarNum)) {
                System.out.println("Se ha encontrado el número " + buscarNum);
            } else {
                System.out.println("El número introducido no existe en la lista.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Introduce un número válido.");
            sc.nextLine();
        }
    }

    public static void buscarYBorrar() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía, no se puede borrar nada.");
            return;
        }
        try {
            System.out.print("Introduce un número para eliminarlo de la lista: ");
            double eliminarNum = sc.nextDouble();
            sc.nextLine();

            if (lista.contains(eliminarNum)) {
                lista.remove(eliminarNum);
                System.out.println("Se ha eliminado el número " + eliminarNum);
            } else {
                System.out.println("Error: El número introducido no existe en la lista.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Introduce un número válido.");
            sc.nextLine();
        }
    }

    public static void convertirArray() {
        Double[] array = lista.toArray(new Double[0]);
        System.out.println("ArrayList convertido a array: " + Arrays.toString(array));
    }

    public static void mostrarTamanio() {
        if (!lista.isEmpty()) {
            System.out.println("La lista contiene " + lista.size() + " elemento(s).");
        } else {
            System.out.println("La lista está vacía.");
        }
    }

    public static void insertarFinal() {
        try {
            System.out.print("Introduce el nuevo elemento para insertar al final: ");
            double valor = sc.nextDouble();
            sc.nextLine();
            lista.add(valor);
            System.out.println("Elemento añadido al final.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Introduce un número válido.");
            sc.nextLine();
        }
    }

    public static void insertarEnPosicion() {
        try {
            System.out.print("Introduce el valor a insertar: ");
            double valor = sc.nextDouble();
            System.out.print("Introduce la posición (0 a " + lista.size() + "): ");
            int pos = sc.nextInt();
            sc.nextLine();

            if (pos >= 0 && pos <= lista.size()) {
                lista.add(pos, valor);
                System.out.println("Elemento insertado en la posición " + pos + ".");
            } else {
                System.out.println("Error: Posición fuera de rango.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Introduce datos numéricos válidos.");
            sc.nextLine();
        }
    }

    public static void borrarPosicion() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }
        try {
            System.out.print("Introduce la posición a borrar (0 a " + (lista.size() - 1) + "): ");
            int pos = sc.nextInt();
            sc.nextLine();

            if (pos >= 0 && pos < lista.size()) {
                double eliminado = lista.remove(pos);
                System.out.println("Elemento " + eliminado + " eliminado de la posición " + pos + ".");
            } else {
                System.out.println("Error: Posición fuera de rango.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Introduce un número entero válido.");
            sc.nextLine();
        }
    }

    public static void sumaYMedia() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía, no se puede calcular suma ni media.");
            return;
        }
        double suma = 0;
        for (double num : lista) {
            suma += num;
        }
        double media = suma / lista.size();
        System.out.println("Suma total: " + suma);
        System.out.println("Media aritmética: " + media);
    }
}
