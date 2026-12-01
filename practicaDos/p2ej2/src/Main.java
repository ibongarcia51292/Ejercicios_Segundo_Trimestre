// --- ENUNCIADO EJ 2 ---
// Guarda las notas de los alumnos y alumnas del curso 141GA. Hay que guardar las notas por asignatura.
// Ten en cuenta que no todos los alumnos o alumnas están matriculados de todas las asignaturas. ´
// Cuando tengas todos los datos, muestra la nota media en la asignatura de programación y la nota media de cada alumno y alumna.

public static Scanner sc = new Scanner(System.in);
public static String[] asignaturasValidas = {"PROG", "LM", "ED", "BD", "ING", "IPE1", "DIGI", "SOST"};
public static ArrayList<String> nombres = new ArrayList<>();
public static ArrayList<ArrayList <String>> asignaturas = new ArrayList<>();
public static ArrayList<ArrayList <Integer>> notas = new ArrayList<>();
void main() {
    try {
        introducirNombre();
        introducirAsignaturas();
        introducirNotas();
    } catch (Exception e) {
        System.out.println("Error, " + e.getClass());
    }
}
public static void introducirNombre(){
    char continuar;
    do {
        System.out.println("Introduce el nombre del alumno/a:");
        String nombre = sc.nextLine().trim();

        if (!nombre.isEmpty()){
            nombres.add(nombre);
            asignaturas.add(new ArrayList<>());
            notas.add(new ArrayList<>());
        } else {
            System.out.println("El nombre no puede estar vacío.");
        }
        System.out.println("¿Quieres continuar? (s/n)");
        String respuesta = sc.nextLine().toLowerCase().trim();
        if (respuesta.isEmpty()){
            continuar = 'n';
        } else {
            continuar = respuesta.charAt(0);
        }
    } while (continuar == 's');
}
public static void introducirAsignaturas(){
    for (int i = 0; i < nombres.size(); i++) {
        System.out.println("\n--- ASIGNATURAS DE " + nombres.get(i) + " ---");
        System.out.println("LISTA DE ASIGNATURAS: " + Arrays.toString(asignaturasValidas));

        char continuar = 's';
        do {


            System.out.println("¿Quieres añadir otra asignatura a " + nombres.get(i) + "? (s/n)");
            String respuesta = sc.nextLine().toLowerCase().trim();
            if (respuesta.isEmpty()){
                continuar = 'n';
            } else {
                continuar = respuesta.charAt(0);
            }
        } while (continuar == 's');
    }
}
public static void introducirNotas(){}
