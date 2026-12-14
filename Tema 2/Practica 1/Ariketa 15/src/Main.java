import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

     static String serie;
    public static int operacionMatematica( int num1,int num2, int contador, int respuesta, String serie){
        int num3 = 0;
        while (contador < respuesta){
            num3 = num1 + num2;
            System.out.println(num3);
            serie = serie + num3;
            contador = contador + 1;
            num1 = num2;
            num2 = num3;

        }
        return num3;
    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int num1 = 0;
        int num2= 1;
        int contador = 2;

        System.out.println("cuantos numeros quieres saber de la serie de Fibonacci?");
        Scanner sc = new Scanner(System.in);
        int respuesta = sc.nextInt();


      int num3 = operacionMatematica(num1, num2,contador, respuesta, serie);

        System.out.println("el numero " + respuesta +" de la serie es " + num3);


    }
}