import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double[] numeros = new double[4];
        try {
            funcionRepetitiva(numeros);
            comparativaLista(numeros);
      } catch (Exception e){
           System.out.println("Ha habido un error inexperado");
        }
    }
    public static void   funcionRepetitiva(double[] numeros) {
        Scanner dc = new Scanner(System.in);
       try{
        for (int x = 0; x < numeros.length; x++) {


            System.out.println("Dime un numero de la posicion " + (x + 1));
            numeros[x] = dc.nextDouble();
        }
        } catch (NumberFormatException e){
               System.out.println("Tienes que poner un numero");

           }
           catch (InputMismatchException e){
               System.out.println("las comas tienen que ser con ,");
           }

    }
    public static void comparativaLista(double[] numeros) throws Exception {
        double max = Arrays.stream(numeros).max().getAsDouble();
        double min = Arrays.stream(numeros).min().getAsDouble();
        System.out.println("El numero minimo de la lista es "+ max);
        System.out.println("el numero maximo de la lista es "+ min);
    }
}