// --- ENUNCIADO EJ 6 ---
//  El usuario nos va a proporcionar a traves del teclado el número de unidades que se vende de los
//  distintos productos con los que trabaja una empresa.
//  Esta empresa trabaja con 10 productos distintos cuyos códigos son: 10, 23, 30, 47, 55, 65,135,256, 526, 663.
//  El usuario cada vez que se realice una venta nos proporcionara el código del producto
//  (hay que comprobar que es válido) y el número de unidades vendidas de ese producto.
//  Al final del día, tenemos que visualizar el número total de unidades vendidas de cada producto
//  y el código del producto, ordenado de menor a mayor por número de unidades vendidas.

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static int[] codigos = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};
    public static int[] unidadesVendidas = new int[codigos.length];

    public static void main(String[] args) {
        registrarVentas();
        ordenarPorUnidades();
        mostrarInforme();
    }

    public static void registrarVentas() {
        char continuar = 's';
        do {
            int indice = pedirCodigoValido();
            int cantidad = pedirUnidades();
            unidadesVendidas[indice] += cantidad;
            System.out.println("Venta registrada para el producto " + codigos[indice] + ".");

            System.out.print("¿Registrar otra venta? (s/n): ");
            String resp = sc.nextLine().trim().toLowerCase();
            continuar = resp.isEmpty() ? 'n' : resp.charAt(0);
        } while (continuar == 's');
    }

    public static int pedirCodigoValido() {
        while (true) {
            try {
                System.out.print("Introduce el código del producto: ");
                int codigo = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < codigos.length; i++) {
                    if (codigos[i] == codigo) {
                        return i;
                    }
                }
                System.out.println("Código no válido. Inténtalo de nuevo.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número entero.");
                sc.nextLine();
            }
        }
    }

    public static int pedirUnidades() {
        while (true) {
            try {
                System.out.print("Introduce las unidades vendidas: ");
                int uds = sc.nextInt();
                sc.nextLine();
                if (uds > 0) {
                    return uds;
                }
                System.out.println("Las unidades deben ser mayores que 0.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Introduce un número entero.");
                sc.nextLine();
            }
        }
    }

    public static void ordenarPorUnidades() {
        for (int i = 0; i < unidadesVendidas.length - 1; i++) {
            for (int j = 0; j < unidadesVendidas.length - 1 - i; j++) {
                if (unidadesVendidas[j] > unidadesVendidas[j + 1]) {
                    int tempUnidades = unidadesVendidas[j];
                    unidadesVendidas[j] = unidadesVendidas[j + 1];
                    unidadesVendidas[j + 1] = tempUnidades;

                    int tempCodigo = codigos[j];
                    codigos[j] = codigos[j + 1];
                    codigos[j + 1] = tempCodigo;
                }
            }
        }
    }

    public static void mostrarInforme() {
        System.out.println("\n--- INFORME DE VENTAS (MENOR A MAYOR UNIDADES) ---");
        for (int i = 0; i < codigos.length; i++) {
            System.out.println("Código: " + codigos[i] + " | Unidades vendidas: " + unidadesVendidas[i]);
        }
    }
}