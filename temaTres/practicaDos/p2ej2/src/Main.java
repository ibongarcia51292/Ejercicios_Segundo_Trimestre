// --- ENUNCIADO EJ 2 ---
// Guarda las notas de los alumnos y alumnas del curso 141GA. Hay que guardar las notas por asignatura.
// Ten en cuenta que no todos los alumnos o alumnas están matriculados de todas las asignaturas.
// Cuando tengas todos los datos, muestra la nota media en la asignatura de programación y la nota media de cada alumno y alumna.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static String[] asignaturasValidas = {"PROG", "LM", "ED", "BD", "ING", "IPE1", "DIGI", "SOST"};
    public static ArrayList<String> nombres = new ArrayList<>();
    public static ArrayList<ArrayList<String>> asignaturas = new ArrayList<>();
    public static ArrayList<ArrayList<Integer>> notas = new ArrayList<>();

    public static void main(String[] args) {
        try {
            introducirNombre();
            introducirAsignaturas();
            introducirNotas();
            mostrarMedias();
        } catch (Exception e) {
            System.out.println("Error, " + e.getClass().getSimpleName());
        }
    }

    public static void introducirNombre() {
        char continuar;
        do {
            System.out.println("Introduce el nombre del alumno/a:");
            String nombre = sc.nextLine().trim();

            if (!nombre.isEmpty()) {
                nombres.add(nombre);
                asignaturas.add(new ArrayList<>());
                notas.add(new ArrayList<>());
            } else {
                System.out.println("El nombre no puede estar vacío.");
            }

            System.out.println("¿Quieres continuar? (s/n)");
            String respuesta = sc.nextLine().toLowerCase().trim();
            if (respuesta.isEmpty()) {
                continuar = 'n';
            } else {
                continuar = respuesta.charAt(0);
            }
        } while (continuar == 's');
    }

    public static void introducirAsignaturas() {
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println("\n--- ASIGNATURAS DE " + nombres.get(i) + " ---");
            System.out.println("LISTA DE ASIGNATURAS: " + Arrays.toString(asignaturasValidas));

            char continuar = 's';
            do {
                System.out.println("Introduce las siglas de la asignatura:");
                String sigla = sc.nextLine().toUpperCase().trim();

                boolean esValida = false;
                for (String valida : asignaturasValidas) {
                    if (valida.equals(sigla)) {
                        esValida = true;
                        break;
                    }
                }

                if (!esValida) {
                    System.out.println("Asignatura no válida.");
                } else if (asignaturas.get(i).contains(sigla)) {
                    System.out.println(nombres.get(i) + " ya tiene matriculada " + sigla + ".");
                } else {
                    asignaturas.get(i).add(sigla);
                    System.out.println("Asignatura " + sigla + " añadida.");
                }

                System.out.println("¿Quieres añadir otra asignatura a " + nombres.get(i) + "? (s/n)");
                String respuesta = sc.nextLine().toLowerCase().trim();
                if (respuesta.isEmpty()) {
                    continuar = 'n';
                } else {
                    continuar = respuesta.charAt(0);
                }
            } while (continuar == 's');
        }
    }

    public static void introducirNotas() {
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println("\n--- NOTAS DE " + nombres.get(i) + " ---");

            for (int j = 0; j < asignaturas.get(i).size(); j++) {
                String sigla = asignaturas.get(i).get(j);
                int nota = -1;
                boolean valida = false;

                do {
                    try {
                        System.out.println("Introduce la nota para " + sigla + " (0 - 10):");
                        nota = sc.nextInt();
                        sc.nextLine();

                        if (nota >= 0 && nota <= 10) {
                            valida = true;
                        } else {
                            System.out.println("La nota debe estar entre 0 y 10.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Introduce un número entero válido.");
                        sc.nextLine();
                    }
                } while (!valida);

                notas.get(i).add(nota);
            }
        }
    }

    public static void mostrarMedias() {
        System.out.println("\n--- MEDIA POR ALUMNO/A ---");
        int sumaProg = 0;
        int contadorProg = 0;

        for (int i = 0; i < nombres.size(); i++) {
            ArrayList<Integer> notasAlumno = notas.get(i);
            ArrayList<String> asigsAlumno = asignaturas.get(i);

            if (notasAlumno.isEmpty()) {
                System.out.println(nombres.get(i) + ": sin asignaturas matriculadas.");
            } else {
                int sumaAlumno = 0;
                for (int j = 0; j < notasAlumno.size(); j++) {
                    int notaActual = notasAlumno.get(j);
                    sumaAlumno += notaActual;

                    if (asigsAlumno.get(j).equals("PROG")) {
                        sumaProg += notaActual;
                        contadorProg++;
                    }
                }
                double mediaAlumno = (double) sumaAlumno / notasAlumno.size();
                System.out.println(nombres.get(i) + " -> Media: " + mediaAlumno);
            }
        }

        System.out.println("\n--- MEDIA EN PROG ---");
        if (contadorProg > 0) {
            double mediaProg = (double) sumaProg / contadorProg;
            System.out.println("Nota media en PROG: " + mediaProg);
        } else {
            System.out.println("No hay notas registradas en PROG.");
        }
    }
}