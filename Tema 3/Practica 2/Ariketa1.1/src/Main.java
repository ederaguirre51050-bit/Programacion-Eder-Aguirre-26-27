import java.sql.Array;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static ArrayList<Double> lista = new ArrayList();
static Scanner dc = new Scanner(System.in);

void main() {
    configurarArray();
}

public static void configurarArray() {
    boolean comprobador = false;
    do {
        try {
            System.out.println("Quieres meter un numero: si (1) no (2)");
            int respuestaIni = dc.nextInt();
            if (respuestaIni != 1 && respuestaIni != 2) {
                throw new Exception("Mete un numero de 1 o 2");
            } else {
                if (respuestaIni == 2) {
                    comprobador = true;
                }
            }
            while (!comprobador) {
                do {
                    try {
                        comprobador = true;
                        System.out.println("Dime un numero");
                        lista.add(dc.nextDouble());
                        System.out.println("Quieres seguir metiendo numeros? (1 si 2 no)");
                        int respuesta = dc.nextInt();
                        if (respuesta != 1 && respuesta != 2) {
                            throw new Exception("Tienes que poner un numero entre el 1 o 2");
                        } else {
                            if (respuesta == 1) {
                                comprobador = false;
                            }
                        }
                    } catch (InputMismatchException e) {
                        System.out.println(e.getClass());
                        comprobador = false;
                        dc.nextLine();
                    } catch (Exception e) {
                        System.out.println(e.getClass() + " " + e.getMessage());
                        comprobador = false;
                    }

                }
                while (!comprobador);
            }
        } catch (InputMismatchException e) {
            System.out.println("porfavor mete un numero");
        } catch (Exception e) {
            System.out.println(e.getMessage() + " " + e.getClass());
        }
    } while (!comprobador);
    System.out.println(lista);
}

public static void mostrarMenu() throws Exception {
    System.out.println("Dime que quieres hacer de este menu? \n" +
            "1 - Añadir numeros a la lista\n" +
            "2 - Solicitar un numero y buscarlo\n" +
            "3 - Solicitar un numero y borrarlo \n" +
            "4 - Convertir el array List a un array\n" +
            "5 - Mostrar el numero de elementos \n" +
            "6 - Insertar un nuevo elemento en la posicion que tu quieras \n" +
            "7 - borrar un elemento en la posicion concreta \n" +
            "8 - calcular la media de toda la lista \n" +
            "9 - salir");
}

public static void menu() throws Exception {
    boolean comprobador = false;
    do {
        try {


        } catch (Exception e) {
            System.out.println(e.getMessage() + " " + e.getClass());
        }

    } while (!comprobador);
}

public static void buscarNum() {
    System.out.println("Que numero estas buscando en tu lista");
    int buscador = dc.nextInt();
    boolean numExiste = false;
    for (int x = 0; x < lista.size(); x++) {
        if (buscador == lista.get(x)) {
            System.out.println("el numero que has elegido existe en la posicion " + x);
            numExiste = true;
        }

    }
    if (!numExiste) {
        System.out.println("tu numero no existe en la tabla");
    }
}

public static void borrarNumBuscado() {
    System.out.println("Que numero quieres borrar de tu lista");
    int buscador = dc.nextInt();
    boolean numExiste = false;
    for (int x = 0; x < lista.size(); x++) {
        if (buscador == lista.get(x)) {
            System.out.println("el numero que has elegido existe en la posicion " + x + " y ahora sera eliminado");
            lista.remove(x);
            x--;
            numExiste = true;
        }

    }
    if (!numExiste) {
        System.out.println("tu numero no existe en la tabla");
    }
}

public static void deArrayListAArray() {
    Double[] array = new Double[lista.size()];
    lista.toArray(array);
    System.out.println(Arrays.toString(array));
}


public static void visualizarValorMaxMIN() {
    try {
        double numMax = 0;
        double numMin = 999999999;
        if (lista.isEmpty()) {

        } else {
            for (int x = 0; x < lista.size(); x++) {


                if (numMax < lista.get(x)) {
                    numMax = lista.get(x);
                }
                if (numMin > lista.get(x)) {
                    numMin = lista.get(x);
                }
            }

        }
        System.out.println("El numero mas grande es " + numMax + " y el numero mas pequeño es " + numMin);
    } catch (Exception e) {
        System.out.println(e.getMessage() + " " + e.getClass());
    }
}
