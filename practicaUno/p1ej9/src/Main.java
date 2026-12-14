// --- ENUNCIADO EJ 9 ---
//  Programa que simule temperaturas registradas en diferentes ciudades durante varios días y horas.
//  Los datos de entrada son:
//  Las ciudades.
//  El número de días.
//  Las temperaturas registradas para cada ciudad, día y hora.
//  Los datos de salida serán:
//  La temperatura media por ciudad.
//  La temperatura media por día.

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int numCiudades = pedirEnteroPositivo("¿Cuántas ciudades vas a registrar?: ");
        String[] ciudades = new String[numCiudades];
        for (int i = 0; i < numCiudades; i++) {
            System.out.print("Nombre de la ciudad " + (i + 1) + ": ");
            ciudades[i] = sc.nextLine().trim();
        }

        int numDias = pedirEnteroPositivo("¿Cuántos días vas a registrar?: ");
        int numHoras = pedirEnteroPositivo("¿Cuántas mediciones por día (horas)? (ej. 24): ");

        double[][][] temps = new double[numCiudades][numDias][numHoras];
        cargarTemperaturas(temps, ciudades);

        mediasPorCiudad(temps, ciudades);
        mediasPorDia(temps, numDias);
    }

    public static int pedirEnteroPositivo(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int val = sc.nextInt();
                sc.nextLine();
                if (val > 0) {
                    return val;
                }
                System.out.println("Introduce un número mayor que 0.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número entero.");
                sc.nextLine();
            }
        }
    }

    public static void cargarTemperaturas(double[][][] temps, String[] ciudades) {
        for (int c = 0; c < temps.length; c++) {
            for (int d = 0; d < temps[c].length; d++) {
                for (int h = 0; h < temps[c][d].length; h++) {
                    while (true) {
                        try {
                            System.out.print("Temp en " + ciudades[c] + " - Día " + (d + 1) + " - Hora " + h + ": ");
                            temps[c][d][h] = sc.nextDouble();
                            sc.nextLine();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Introduce un número válido.");
                            sc.nextLine();
                        }
                    }
                }
            }
        }
    }

    public static void mediasPorCiudad(double[][][] temps, String[] ciudades) {
        System.out.println("\n--- TEMPERATURA MEDIA POR CIUDAD ---");
        for (int c = 0; c < temps.length; c++) {
            double suma = 0;
            int total = 0;
            for (int d = 0; d < temps[c].length; d++) {
                for (int h = 0; h < temps[c][d].length; h++) {
                    suma += temps[c][d][h];
                    total++;
                }
            }
            System.out.println(ciudades[c] + ": " + (suma / total) + " ºC");
        }
    }

    public static void mediasPorDia(double[][][] temps, int numDias) {
        System.out.println("\n--- TEMPERATURA MEDIA POR DÍA ---");
        for (int d = 0; d < numDias; d++) {
            double suma = 0;
            int total = 0;
            for (int c = 0; c < temps.length; c++) {
                for (int h = 0; h < temps[c][d].length; h++) {
                    suma += temps[c][d][h];
                    total++;
                }
            }
            System.out.println("Día " + (d + 1) + ": " + (suma / total) + " ºC");
        }
    }
}