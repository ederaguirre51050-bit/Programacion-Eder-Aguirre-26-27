import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner dc = new Scanner(System.in);
        System.out.println("Dime 2 frase con sufijo y prefijo");
        String frase1 = dc.next();
        String frase2 = dc.next();
        int frasesu1 = frase1.length() - 3;
        int frasesu2 = frase1.length() - 3;

        if (frase1.substring(0-1) == "in");
        System.out.println("la frase 1 tiene un prefijo");

        if (frase2.substring(0-1) == "in");
        System.out.println("la frase 2 tiene un prefijo");

        if (frase1.substring(frase1.length() - frasesu1) == "ble");
        System.out.println("la frase 1 tiene un sufijo");

        if (frase2.substring(frase2.length() - frasesu1) == "ble");
        System.out.println("la frase 2 tiene un sufijo");








    }
}