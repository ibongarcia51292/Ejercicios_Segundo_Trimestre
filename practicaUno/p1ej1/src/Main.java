// --- ENUNCIADO EJ 1 ---
//  Crear un array de 10 elementos para guardar en el valores de tipo real
//  (float o double) que iremos introduciendo por teclado. Posteriormente
//  visualizar el valor maximo y el mínimo.

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        double[] array = new double[10];
        entradaDatos(array);
        calcularMinMax(array);
    }

    public static void entradaDatos(double[] array) {
        for (int i = 0; i < array.length; i++) {
            try {
                System.out.println("Introduce un número para la posición " + (i+1) + "/" + array.length + ":");
                array[i] = sc.nextDouble();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error, clase del error: " + e.getClass());
                sc.nextLine();
                i--;
            }
        }
    }
        public static void calcularMinMax ( double[] array){
            double valorMin = array[0];
            double valorMax = array[0];
            for (double num : array) {
                if (num < valorMin) {
                    valorMin = num;
                }
                if (num > valorMax) {
                    valorMax = num;
                }
            }
            System.out.println("El valor máximo del array es " + valorMax);
            System.out.println("El valor mínimo del array es " + valorMin);
        }
    }