import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int capacidadDeLista = 0;

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
preguntarCapacidadDeLista();
creacionDeLista();

    }
    public static int generadorDeNumerosAleatorios(int numeroAletaroio)throws Exception{
        numeroAletaroio = (int) (Math.random() * 100);
        return numeroAletaroio;
    }
    public static void creacionDeLista (){
      try {
        int numeroAleatorio =  0;
              numeroAleatorio = generadorDeNumerosAleatorios(numeroAleatorio);
       int[] numeros = new int[capacidadDeLista];
        for (int x = 0; x < numeros.length; x++){
            numeros[x] = generadorDeNumerosAleatorios(numeroAleatorio);
        }
        operacionesLista(numeros);
    }catch (Exception e){
          System.out.println("Problemas");
      }
    }
    public static void operacionesLista(int[] numeros){

        System.out.println(Arrays.toString(numeros)
        );
         System.out.println("Esta es la suma de toda la lista "+Arrays.stream(numeros).sum());

    }
    public static void preguntarCapacidadDeLista() {
       boolean comprobador = false;
        do {
            try {
            Scanner dc = new Scanner(System.in);
            System.out.println("Cuantos numeros quieres agregar");
            capacidadDeLista = dc.nextInt();
            comprobador = true;
        } catch (MatchException e){
            System.out.println("Tienes que poner un numero");
            }
        }
        while (!comprobador);
    }
}
