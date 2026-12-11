// --- ENUNCIADO EJ 1 ---
//  Crea un arraylist para guardar valores de tipo real (Float o Double)
//  que iremos introduciendo por teclado hasta finalizar (mientras quiera continuar).
//  Posteriormente muestra un menú para que el usuario pueda realizar las siguientes operaciones:
//  a) Visualizar el valor máximo y el mínimo.
//  b) Solicitar un número y buscarlo. Muestra un mensaje indicando si lo has encontrado o no.
//  c) Solicitar un número, buscarlo y borrarlo. Sino se encuentra muestra un mensaje de error.
//  d) Convertir el arrayList en un array.
//  e) Si no está vacío, mostrar el número de elementos que contiene. ´
//  f) Insertar un nuevo elemento por el final.
//  g) Insertar un nuevo elemento en la posicion que te indique el usuario.
//  h) Borrar un elemento de una posición concreta.
//  i) Calcular la suma y la media aritmética de los valores contenidos. ´
//  j) Finalizar.

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public static boolean error;
public static ArrayList<Double> lista = new ArrayList<>();
public static Scanner sc = new Scanner(System.in);
void main() {
    primerDato();
    menu();
}
public static void primerDato(){
    char respuesta = 's';
    do {
        try {
            System.out.print("Introduce un valor para la lista: ");
            double valor = sc.nextDouble();
            sc.nextLine();
            lista.add(valor);

            System.out.print("¿Quieres continuar? (s/n): ");
            respuesta = Character.toLowerCase(sc.nextLine().charAt(0));
        } catch (InputMismatchException e) {
            System.out.println("Error: Introduce un número válido.");
            sc.nextLine();
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Debes introducir 's' o 'n'.");
        }
    } while (respuesta != 'n');
}
public static void menu(){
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

        try {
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
        } catch (Exception e) {
            System.out.println("Error en el menú: " + e.getClass());
        }
    } while (opcion != 'j');
}
public static void maxMin(){
    do {
        error = true;
        if (lista.isEmpty()){
            System.out.println("La lista está vacía, necesitas al menos dos valores.");
        }
        double min = lista.getFirst();
        double max = lista.getFirst();
        for (double num : lista) {
            if (num < min){
                min = num;
            }
            if (num > max){
                max = num;
            }
            error = false;
        }
        System.out.println("El valor máximo es " + max);
        System.out.println("El valor mínimo es " + min);
    } while (error);
}
public static void buscarNumero(){
    System.out.println("Introduce un número para buscarlo en la lista:");
    double buscarNum = sc.nextDouble();
    if (lista.contains(buscarNum)){
        System.out.println("Se ha encontrado el número " + buscarNum);
    } else {
        System.out.println("El número introducido no existe en la lista.");
    }
}
public static void buscarYBorrar(){
    System.out.println("Introduce un número para eliminarlo de la lista:");
    double eliminarNum = sc.nextDouble();
    if (lista.contains(eliminarNum)){
        lista.remove(eliminarNum);
        System.out.println("Se ha eliminado el número " + eliminarNum);
    } else {
        System.out.println("El número introducido no existe en la lista.");
    }
}
public static void convertirArray(){
Double[] array = new Double[lista.size()];
array = lista.toArray(array);
}
public static void mostrarTamanio(){}
public static void insertarFinal(){}
public static void insertarEnPosicion(){}
public static void borrarPosicion(){}
public static void sumaYMedia(){}
