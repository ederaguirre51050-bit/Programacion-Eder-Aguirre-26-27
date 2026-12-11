//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.swing.*;

static Map<Integer, String> map = new HashMap<>();
static Scanner dc = new Scanner(System.in);

void main() {

}

public static void menu() {
    int selecciones = JOptionPane.showOptionDialog(null, "Que opcion quieres hacer?", "Toma una opcion", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"añadir un numero", "Borrar un numero", "Buscar un numero", "Borrar por nombre", "Buscar por nombre", "Salir"}, ("añadir un numero"));
    if (selecciones != -1) {
        switch (selecciones) {
            case 0:
                anadirNumero();
                break;
            case 1:
                borrarNumero();
                break;
            case 2:

        }
    }

}

public static void anadirNumero() {
    boolean comprobador = true;
    do {
        try {
            System.out.println("Dime un nombre para añadir");
            String nombre = dc.nextLine();
            System.out.println("Dime el numero de telefono de esta persona");
            int numero = dc.nextInt();
            if (numero < 100000000 || numero > 999999999) {
                throw new Exception("Tienes que poner un numero de 9 digitos");
            } else {
                comprobador = true;
                map.put(numero, nombre);
            }
        } catch (InputMismatchException e) {
            System.out.println("Acuerdate de que tienes que poner un numero no letras");
            dc.nextLine();
            comprobador = false;
        } catch (Exception e) {
            System.out.println(e.getMessage() + " " + e.getClass());
            comprobador = false;
            dc.nextLine();

        }
    } while (!comprobador);
}

public static void borrarNumero() {
    boolean comprobador;
    do {
        try {
            comprobador = map.isEmpty();
            if (comprobador) {
                System.out.println("La lista esta vacia no puedes borrar ningun numero");
            } else {
                System.out.println("Que numero quieres borrar");
                int numero = dc.nextInt();
                boolean comprobadorDeNumeros = map.containsKey(numero);
                if (comprobadorDeNumeros) {
                    map.remove(numero);
                    System.out.println("Numero eliminado correctamente");
                } else {
                    throw new Exception("Ese numero no existe porfavor introduce otro numero, esta es la lista de los numero que tenemos por si te ayuda a escribir un nuevo numero " + map.toString());
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("solo puedes poner numeros " + e.getClass());
            comprobador = false;
            dc.nextLine();
        } catch (Exception e) {
            System.out.println(e.getMessage() + " " + e.getClass());
            comprobador = false;
        }
    } while (comprobador);

}

public static void buscarNumero() {
    System.out.println("Dime un numero que estes buscando");


}