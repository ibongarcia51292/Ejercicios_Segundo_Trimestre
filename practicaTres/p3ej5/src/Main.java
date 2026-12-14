// --- ENUNCIADO EJ 5 ---
//  Un refugio de animales necesita un programa que les permita gestionar su inventario de animales.
//  Los datos se manejarán con diferentes estructuras:
//  un array para especies comunes que aceptan,
//  un ArrayList para registrar animales rescatados,
//  un Map para asociar cada animal con su cuidador o cuidadora y una cola para entregar a los animales en adopción.
//  Especies que el refugio acepta: perro, gato, conejo, loro y tortuga.
//  Animales rescatados (ArrayList): cada elemento será una cadena con el nombre del animal y su especie (por ejemplo, Luna - Perro).
//  Esta lista debe permitir agregar y eliminar animales según sean admitidos o llevados a la cola de adopción.
//  Relación cuidador-animal.
//  Map para almacenar la relación entre el nombre de un animal (clave) y el nombre de su cuidador asignado (valor).
//  Por ejemplo:
//  Clave: Luna Valor: María
//  Cuando los animales son rescatados y están bien, pasan de la lista de animales rescatados a la cola de animales en espera de adopción. ´
//  Implementa un menu para realizar las siguientes operaciones:
//  a) Ver especies aceptadas.
//  b) Agregar un nuevo animal al listado de rescatados.
//  c) Asignar un cuidador a un animal.
//  d) Pasar un animal a la cola de espera de adopción.
//  e) Adoptar un animal.
//  f) Lista todos los animales y sus cuidadores actuales.
//  g) Salir

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static String[] arrayEspecies = {"Perro", "Gato", "Conejo", "Loro", "Tortuga"};
    public static ArrayList<String> alAnimalesRescatados = new ArrayList<>();
    public static Map<String, String> mapAnimalCuidador = new HashMap<>();
    public static Queue<String> colaAdopcion = new LinkedList<>();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        char opcion = ' ';
        do {
            System.out.println("\n--- REFUGIO DE ANIMALES ---");
            System.out.println("a) Ver especies aceptadas");
            System.out.println("b) Agregar un nuevo animal al listado de rescatados");
            System.out.println("c) Asignar un cuidador a un animal");
            System.out.println("d) Pasar un animal a la cola de espera de adopción");
            System.out.println("e) Adoptar un animal");
            System.out.println("f) Listar todos los animales y sus cuidadores actuales");
            System.out.println("g) Salir");
            System.out.print("Elige una opción: ");

            String entrada = sc.nextLine().trim().toLowerCase();
            opcion = entrada.isEmpty() ? ' ' : entrada.charAt(0);

            switch (opcion) {
                case 'a' -> verEspecies();
                case 'b' -> agregarRescatado();
                case 'c' -> asignarCuidador();
                case 'd' -> pasarAColaAdopcion();
                case 'e' -> adoptarAnimal();
                case 'f' -> listarAnimalesYCuidador();
                case 'g' -> System.out.println("Cerrando gestión del refugio...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 'g');
    }

    public static void verEspecies() {
        System.out.println("--- ESPECIES ACEPTADAS ---");
        for (String especie : arrayEspecies) {
            System.out.println("- " + especie);
        }
    }

    public static boolean esEspecieValida(String especie) {
        for (String s : arrayEspecies) {
            if (s.equalsIgnoreCase(especie)) {
                return true;
            }
        }
        return false;
    }

    public static void agregarRescatado() {
        System.out.print("Nombre del animal: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Especie: ");
        String especie = sc.nextLine().trim();

        if (nombre.isEmpty() || especie.isEmpty()) {
            System.out.println("Nombre y especie no pueden estar vacíos.");
            return;
        }
        if (!esEspecieValida(especie)) {
            System.out.println("Especie no aceptada por el refugio.");
            return;
        }

        // Formato normalizado: "Nombre - Especie"
        String especieNormalizada = especie.substring(0, 1).toUpperCase() + especie.substring(1).toLowerCase();
        String registro = nombre + " - " + especieNormalizada;
        alAnimalesRescatados.add(registro);
        System.out.println("Añadido a rescatados: " + registro);
    }

    public static void asignarCuidador() {
        System.out.print("Nombre del animal: ");
        String nombreAnimal = sc.nextLine().trim();
        System.out.print("Nombre del cuidador/a: ");
        String cuidador = sc.nextLine().trim();

        if (nombreAnimal.isEmpty() || cuidador.isEmpty()) {
            System.out.println("Datos incompletos.");
            return;
        }
        mapAnimalCuidador.put(nombreAnimal, cuidador);
        System.out.println("Cuidador/a '" + cuidador + "' asignado/a a '" + nombreAnimal + "'.");
    }

    public static void pasarAColaAdopcion() {
        if (alAnimalesRescatados.isEmpty()) {
            System.out.println("No hay animales en la lista de rescatados.");
            return;
        }
        System.out.println("--- RESCATADOS DISPONIBLES ---");
        for (int i = 0; i < alAnimalesRescatados.size(); i++) {
            System.out.println(i + ") " + alAnimalesRescatados.get(i));
        }
        System.out.print("Escribe el nombre exacto del animal que pasa a adopción: ");
        String nombreBuscado = sc.nextLine().trim();

        for (int i = 0; i < alAnimalesRescatados.size(); i++) {
            String item = alAnimalesRescatados.get(i);
            String nombreItem = item.split(" - ")[0].trim();
            if (nombreItem.equalsIgnoreCase(nombreBuscado)) {
                alAnimalesRescatados.remove(i);
                colaAdopcion.add(item);
                System.out.println(item + " ha pasado a la cola de adopción.");
                return;
            }
        }
        System.out.println("No se encontró un animal con ese nombre en rescatados.");
    }

    public static void adoptarAnimal() {
        if (colaAdopcion.isEmpty()) {
            System.out.println("No hay animales en la cola de adopción.");
            return;
        }
        String adoptado = colaAdopcion.poll();
        String nombreAnimal = adoptado.split(" - ")[0].trim();
        mapAnimalCuidador.remove(nombreAnimal);
        System.out.println("¡Enhorabuena! Se ha adoptado a: " + adoptado);
    }

    public static void listarAnimalesYCuidador() {
        System.out.println("\n--- RESCATADOS ---");
        if (alAnimalesRescatados.isEmpty()) {
            System.out.println("(Ninguno)");
        } else {
            for (String a : alAnimalesRescatados) {
                System.out.println("- " + a);
            }
        }

        System.out.println("\n--- EN COLA DE ADOPCIÓN (FIFO) ---");
        if (colaAdopcion.isEmpty()) {
            System.out.println("(Ninguno)");
        } else {
            for (String a : colaAdopcion) {
                System.out.println("- " + a);
            }
        }

        System.out.println("\n--- CUIDADORES ASIGNADOS ---");
        if (mapAnimalCuidador.isEmpty()) {
            System.out.println("(Ninguno asignado)");
        } else {
            for (Map.Entry<String, String> entry : mapAnimalCuidador.entrySet()) {
                System.out.println("- Animal: " + entry.getKey() + " -> Cuidador/a: " + entry.getValue());
            }
        }
    }
}