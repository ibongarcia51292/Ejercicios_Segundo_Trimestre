// --- ENUNCIADO EJ 1 ---
// Escribe un programa que pida los datos necesarios para calcular la longitud de una circunferencia (2 * PI * radio),
// su área (PI * radio * radio) y el volumen de una esfera (4 * PI * radio * radio * radio / 3).

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radio = 0;
        boolean error = true;

        do {
            try {
                System.out.print("Introduce el radio: ");
                radio = sc.nextDouble();
                sc.nextLine();

                if (radio >= 0) {
                    error = false;
                } else {
                    System.out.println("Error: el radio no puede ser menor que 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: introduce un número válido.");
                sc.nextLine();
            }
        } while (error);

        Circunferencia circunferencia = new Circunferencia(radio);

        System.out.println("\nLa longitud de la circunferencia es de " + circunferencia.getLongitud());
        System.out.println("El área del círculo es de " + circunferencia.getArea());
        System.out.println("El volumen de la esfera es de " + circunferencia.getVolumen());
    }
}