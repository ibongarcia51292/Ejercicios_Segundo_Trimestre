private static ArrayList<Double> lista = new ArrayList<>();
private static Scanner sc = new Scanner(System.in);
void main() {
    char respuesta = 's';
    do {
        try {
            System.out.println("Introduce un valor para la lista:");
            lista.add(sc.nextDouble());
            sc.nextLine();
            System.out.println("¿Quieres continuar? (s/n)");
            respuesta = Character.toLowerCase(sc.nextLine().charAt(0));
            llenarArray();
        } catch (Exception e) {
            System.out.println("ERROR, " + e.getClass());
        }
    } while (respuesta != 'n');
    System.out.println("Finalizando programa...");
}
public static void llenarArray(){
    for (int i = 0; i < lista.size(); i++) {
        System.out.println("Introduce un valor para la lista ("+(i+1)+"/"+lista.size()+"):");
        lista.add(sc.nextDouble());
        sc.nextLine();
        System.out.println(lista.get(i));
    }
}
