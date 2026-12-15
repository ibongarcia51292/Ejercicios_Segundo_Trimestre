// --- ENUNCIADO EJ 2 ---
//  Crea una cola en la que guardar la fecha de caducidad de unos productos y en otra coincidente guarda el nombre de los productos.
//  Posteriormente, solicita una fecha y elimina de las colas los productos caducados.

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Queue<String> nombresProductos = new LinkedList<>();
    public static Queue<LocalDate> fechasCaducidad = new LinkedList<>();
    public static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        cargarProductos();
        eliminarCaducados();
        mostrarRestantes();
    }

    public static void cargarProductos() {
        char seguir = 's';
        do {
            System.out.print("Nombre del producto: ");
            String nombre = sc.nextLine().trim();

            LocalDate fecha = pedirFecha("Fecha de caducidad (dd-MM-yyyy): ");
            if (!nombre.isEmpty() && fecha != null) {
                nombresProductos.add(nombre);
                fechasCaducidad.add(fecha);
            }

            System.out.print("¿Añadir otro producto? (s/n): ");
            String resp = sc.nextLine().trim().toLowerCase();
            seguir = resp.isEmpty() ? 'n' : resp.charAt(0);
        } while (seguir == 's');
    }

    public static LocalDate pedirFecha(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String texto = sc.nextLine().trim();
                return LocalDate.parse(texto, formato);
            } catch (DateTimeParseException e) {
                System.out.println("Formato incorrecto. Usa dd-MM-yyyy (ej. 25-12-2026).");
            }
        }
    }

    public static void eliminarCaducados() {
        if (nombresProductos.isEmpty()) {
            System.out.println("No hay productos en la cola.");
            return;
        }
        LocalDate fechaCorte = pedirFecha("Introduce la fecha de referencia para comprobar caducados (dd-MM-yyyy): ");

        Iterator<String> itNombre = nombresProductos.iterator();
        Iterator<LocalDate> itFecha = fechasCaducidad.iterator();

        while (itNombre.hasNext() && itFecha.hasNext()) {
            String prod = itNombre.next();
            LocalDate cad = itFecha.next();

            if (!cad.isAfter(fechaCorte)) {
                itNombre.remove();
                itFecha.remove();
                System.out.println("Eliminado por caducado: " + prod + " (" + cad.format(formato) + ")");
            }
        }
    }

    public static void mostrarRestantes() {
        System.out.println("\n--- PRODUCTOS NO CADUCADOS ---");
        if (nombresProductos.isEmpty()) {
            System.out.println("No quedan productos.");
            return;
        }
        Iterator<String> itNombre = nombresProductos.iterator();
        Iterator<LocalDate> itFecha = fechasCaducidad.iterator();
        while (itNombre.hasNext() && itFecha.hasNext()) {
            System.out.println("- " + itNombre.next() + " | Caduca: " + itFecha.next().format(formato));
        }
    }
}