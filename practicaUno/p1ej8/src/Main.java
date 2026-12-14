// --- ENUNCIADO EJ 8 ---
//  Escribe un programa en Java que gestione las notas de una clase.
//  El programa debe pedir al usuario el número de alumnos y el número de asignaturas.
//  Posteriormente, solicitará la nota de cada alumno en cada asignatura.
//  El programa debe calcular la media de cada alumno, de cada asignatura y la nota más alta y la más baja de todas.

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int numAlumnos = pedirEnteroPositivo("Introduce el número de alumnos: ");
        int numAsignaturas = pedirEnteroPositivo("Introduce el número de asignaturas: ");

        double[][] notas = new double[numAlumnos][numAsignaturas];
        pedirNotas(notas);

        mostrarMediasPorAlumno(notas);
        mostrarMediasPorAsignatura(notas);
        mostrarExtremos(notas);
    }

    public static int pedirEnteroPositivo(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = sc.nextInt();
                sc.nextLine();
                if (valor > 0) {
                    return valor;
                }
                System.out.println("Debe ser mayor que 0.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número entero.");
                sc.nextLine();
            }
        }
    }

    public static void pedirNotas(double[][] notas) {
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                while (true) {
                    try {
                        System.out.print("Nota del alumno " + (i + 1) + ", asignatura " + (j + 1) + " (0-10): ");
                        double nota = sc.nextDouble();
                        sc.nextLine();
                        if (nota >= 0 && nota <= 10) {
                            notas[i][j] = nota;
                            break;
                        }
                        System.out.println("La nota debe estar entre 0 y 10.");
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Introduce un número válido.");
                        sc.nextLine();
                    }
                }
            }
        }
    }

    public static void mostrarMediasPorAlumno(double[][] notas) {
        System.out.println("\n--- MEDIA POR ALUMNO ---");
        for (int i = 0; i < notas.length; i++) {
            double suma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                suma += notas[i][j];
            }
            System.out.println("Alumno " + (i + 1) + ": " + (suma / notas[i].length));
        }
    }

    public static void mostrarMediasPorAsignatura(double[][] notas) {
        System.out.println("\n--- MEDIA POR ASIGNATURA ---");
        int numAsignaturas = notas[0].length;
        for (int j = 0; j < numAsignaturas; j++) {
            double suma = 0;
            for (int i = 0; i < notas.length; i++) {
                suma += notas[i][j];
            }
            System.out.println("Asignatura " + (j + 1) + ": " + (suma / notas.length));
        }
    }

    public static void mostrarExtremos(double[][] notas) {
        double max = notas[0][0];
        double min = notas[0][0];

        for (double[] fila : notas) {
            for (double n : fila) {
                if (n > max) max = n;
                if (n < min) min = n;
            }
        }
        System.out.println("\nNota más alta: " + max);
        System.out.println("Nota más baja: " + min);
    }
}