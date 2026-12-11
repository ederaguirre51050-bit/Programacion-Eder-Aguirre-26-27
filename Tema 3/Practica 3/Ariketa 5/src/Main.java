//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static String[] especiesComunes = {"perro", "gato", "conejo", "loro", "tortuga"};
static ArrayList<String> animalesRescatados = new ArrayList<>();
static Map<String, String> map = new HashMap<>();
static Queue<String> listaDeAdopcion = new LinkedList<>();
static Scanner dc = new Scanner(System.in);

void main() {
mostrarEspecies();
}
public static void mostrarEspecies(){
    System.out.println(Arrays.stream(especiesComunes).toList());
}

public static void rescatarEspecie(){
   boolean comprobador = false;
    do {
        System.out.println("Dime el nombre del animal que quieres rescatar y su especie");


        animalesRescatados.add();
    }while (!comprobador);
}