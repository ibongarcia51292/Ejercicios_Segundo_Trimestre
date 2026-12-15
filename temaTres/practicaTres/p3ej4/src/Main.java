// --- ENUNCIADO EJ 4 ---
//  Guarda en contactos el nombre y el número de teléfono (map) de los compañeros de clase.
//  Luego muestra un menú con las siguientes opciones:
//1.- Añadir un nuevo número.
//2.- Borrar un número.
//3.- Buscar un número.
//4.- Borrar por nombre.
//5.- Buscar por nombre.
//6.- Salir.

import java.util.*;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Map<String, String> agenda = new HashMap<>();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        int opcion = 0;
        do {
            System.out.println("\n--- AGENDA DE COMPAÑEROS ---");
            System.out.println("1.- Añadir un nuevo número");
            System.out.println("2.- Borrar un número");
            System.out.println("3.- Buscar un número");
            System.out.println("4.- Borrar por nombre");
            System.out.println("5.- Buscar por nombre");
            System.out.println("6.- Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1 -> anadirContacto();
                    case 2 -> borrarPorNumero();
                    case 3 -> buscarPorNumero();
                    case 4 -> borrarPorNombre();
                    case 5 -> buscarPorNombre();
                    case 6 -> System.out.println("Saliendo de la agenda...");
                    default -> System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número del 1 al 6.");
                sc.nextLine();
            }
        } while (opcion != 6);
    }

    public static void anadirContacto() {
        System.out.print("Nombre del compañero/a: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Número de teléfono: ");
        String telefono = sc.nextLine().trim();

        if (nombre.isEmpty() || telefono.isEmpty()) {
            System.out.println("Nombre y teléfono son obligatorios.");
            return;
        }
        agenda.put(nombre, telefono);
        System.out.println("Contacto guardado.");
    }

    public static void borrarPorNumero() {
        System.out.print("Número a borrar: ");
        String telefono = sc.nextLine().trim();
        ArrayList<String> clavesAEliminar = new ArrayList<>();

        for (Map.Entry<String, String> entrada : agenda.entrySet()) {
            if (entrada.getValue().equals(telefono)) {
                clavesAEliminar.add(entrada.getKey());
            }
        }

        if (!clavesAEliminar.isEmpty()) {
            for (String clave : clavesAEliminar) {
                agenda.remove(clave);
            }
            System.out.println("Número eliminado de la agenda.");
        } else {
            System.out.println("No se encontró ningún contacto con ese número.");
        }
    }

    public static void buscarPorNumero() {
        System.out.print("Número a buscar: ");
        String telefono = sc.nextLine().trim();
        boolean encontrado = false;

        for (Map.Entry<String, String> entrada : agenda.entrySet()) {
            if (entrada.getValue().equals(telefono)) {
                System.out.println("Número encontrado -> Nombre: " + entrada.getKey() + " | Tel: " + entrada.getValue());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No existe ningún contacto con el número " + telefono);
        }
    }

    public static void borrarPorNombre() {
        System.out.print("Nombre a borrar: ");
        String nombre = sc.nextLine().trim();
        if (agenda.remove(nombre) != null) {
            System.out.println("Contacto '" + nombre + "' eliminado.");
        } else {
            System.out.println("No se encontró el contacto '" + nombre + "'.");
        }
    }

    public static void buscarPorNombre() {
        System.out.print("Nombre a buscar: ");
        String nombre = sc.nextLine().trim();
        if (agenda.containsKey(nombre)) {
            System.out.println("Teléfono de " + nombre + ": " + agenda.get(nombre));
        } else {
            System.out.println("No existe el contacto '" + nombre + "'.");
        }
    }
}