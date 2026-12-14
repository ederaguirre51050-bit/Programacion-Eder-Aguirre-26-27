import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("que nota has sacado?");
        int nota;
        Scanner sc = new Scanner(System.in);
        nota = sc.nextByte();
        if (nota < 5)
            System.out.println("Has suspendido");
        else
            System.out.println("Has aprobado");



    }
}