// --- ENUNCIADO EJ 2 ---
// Crea una agenda con los datos de los alumnos de clase. De cada alumno guarda su código, nombre, domicilio y teléfono.
// Una vez introducido sus datos, se visualizarán los datos del alumno que corresponda con un código tecleado.


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static HashMap<Integer, Alumno> agenda = new HashMap<>();
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        registrarAlumno();
        buscarAlumno();
    }

    public static void registrarAlumno(){
        char continuar = 's';
        while (continuar == 's'){
            try {
                System.out.println("Introduce el código del alumno/a:");
                int codigo = sc.nextInt();
                sc.nextLine();

                if (agenda.containsKey(codigo)){
                    System.out.println("Ya existe un alumno/a registrado con el código " + codigo);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void buscarAlumno(){}
}