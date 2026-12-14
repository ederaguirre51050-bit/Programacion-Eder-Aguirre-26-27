import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner dc = new Scanner(System.in);
        System.out.println("Hola, dime una frase y 2 numeros");
        String frase = dc.nextLine();
        int num1 = dc.nextInt() - 1;
        int num2 = dc.nextInt() - 1;
        System.out.printf("Hola tu frase es %s y tus dos numeros son %d y %d", frase,num1,num2);
        String letra1 = Character.toString(frase.charAt(num1));
        String letra2 = Character.toString(frase.charAt(num2));

        System.out.println(" Tus letras son la " + letra1.toUpperCase()+  " y la letra " + letra2.toUpperCase());
    }
}