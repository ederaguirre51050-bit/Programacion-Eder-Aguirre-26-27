import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void alreves(String frase)

    {
        String entera = "";

         int limite= frase.length() -1 ;
         int contando = limite;
         for (int x =0; x <= limite;x++){
             char sumar = frase.charAt(contando);
             entera = entera + sumar;
             contando = contando - 1;
         }
         System.out.println(entera);

    }
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("dime una frase");
        Scanner sc = new Scanner(System.in);
        String frase= sc.nextLine();
        alreves(frase);


    }
}