import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int diaInt = 0;
        Scanner dc = new Scanner(System.in);
        String mes = dc.nextLine();
        String ano = dc.nextLine();
        do {

            System.out.println("Dime un dia");
            String dia = dc.nextLine();
            diaInt = Integer.parseInt(dia);
        }
        while(diaInt > 31 && diaInt);

    }
}