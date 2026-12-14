import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner dc = new Scanner(System.in);
        System.out.println("porfavor dime tu numero");
        String numero = dc.nextLine();
        Pattern pat = Pattern.compile("^\\+[1-9]+ [1-9]{3} [1-9]{3} [1-9]{3}$|^[1-9]{3} [1-9]{3} [1-9]{3}$|^\\+[1-9]+-[1-9]{3}-[1-9]{3}-[1-9]{3}$|^[1-9]{3}-[1-9]{3}-[1-9]{3}$");
        Matcher mat = pat.matcher(numero);
        if (mat.matches()){
            System.out.println("Este numero es correcto");
        }
        else {
            System.out.println("ggs");
        }

    }
}
