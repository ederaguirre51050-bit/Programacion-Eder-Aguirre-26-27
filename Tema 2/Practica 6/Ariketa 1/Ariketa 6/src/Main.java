import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    frase();
    repetitivaDeLetras();
    fechaCaducidad();
    unidadesFuncion();

    }
    public static void unidadesFuncion(){
        Scanner dc = new Scanner(System.in);
        System.out.println("Dime la cantidad de 10 prodcutos");
        int productosNuevos;
        int productosFinales = 0;

        for (int x=1;x<=3;x++){
            productosNuevos = dc.nextInt();
            if (productosNuevos > productosFinales){
                productosFinales = productosNuevos;
            }

        }
        System.out.println("este es el producto que mas prodcutos tiene " + productosFinales);
    }
    public static void fechaCaducidad (){
        System.out.println("Ahora dime la fecha de caducidad de cada uno de ellos tiene que tener este formato yyyy/MM/dd");
        Scanner dc = new Scanner(System.in);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate viejo = LocalDate.of(9999,12,31);
        LocalDate tiempoFinal = LocalDate.now();
        for (int x=1; x<=10; x++) {
            String caducidadString = dc.nextLine();
            LocalDate caducidad = LocalDate.parse(caducidadString, formato);
            if (caducidad.isAfter(viejo)){
                tiempoFinal =  caducidad;
            }

        }
        System.out.println("este es el producto que antes caduca " + tiempoFinal);
    }
    public static void frase (){
        System.out.println("Porfavor dime 10 productos que tengan estas caracteristicas. Un nombre, una descripcion, el numero de unidades que disponemos y fecha de caducidad");
    }
    public static void repetitivaDeLetras (){
        System.out.println("primero empieza con el nombre de los productos");
        Scanner dc = new Scanner(System.in);
        int contadorletras = 0;
        StringBuilder nombrepro = new StringBuilder(100);
        String ultimoNombre = "";
        for (int x=1;x<=10;x++)
        {

            nombrepro.append(dc.nextLine());
            int contadorLetrasNuevo = nombrepro.length();
            if (contadorLetrasNuevo > contadorletras){
                contadorletras = contadorLetrasNuevo;
                ultimoNombre = nombrepro.toString();
            }
            nombrepro.delete(0,nombrepro.length());
        }
        System.out.println("Este es el nombre con mas caracteres " + ultimoNombre);
    }
}