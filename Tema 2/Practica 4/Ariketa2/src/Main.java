import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       try {
           StringBuilder frase = new StringBuilder(100);
           System.out.println("dime una frase que tenga un numero");
           Scanner dc = new Scanner(System.in);
           String fraseSB = dc.nextLine();
           cadenaDeCaracteres(frase, fraseSB);
           letra(frase);
           formateador();
       }
       catch (Exception e) {
           System.out.println("ha habido un error inexperado" + e.getMessage() + e.getCause());

        }

    }


    public static StringBuilder cadenaDeCaracteres(StringBuilder frase, String fraseSB) {
        frase.append(fraseSB);
        System.out.println(frase);
        return frase;


    }

    public static void letra(StringBuilder frase) {

       try {


           Scanner dc = new Scanner(System.in);
           System.out.println("dime un numero y te dire que letra es");
           int letraFra = dc.nextInt();
           char letrafin = frase.charAt(letraFra);
           System.out.println("el numero que has elegido es " + letrafin);
       }
       catch (InputMismatchException e){
           System.out.println("tienes que poner un numero" + e.getMessage() + e.getCause());
       }
    }

    public static void formateador() {
        try {
            System.out.println("dime una fecha de este formato yyyy/MM/dd");
            Scanner dc = new Scanner(System.in);
            DateTimeFormatter forma = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            String stringfecha = dc.nextLine();
            LocalDate fecha = LocalDate.parse(stringfecha, forma);
            System.out.println(fecha);


        }
        catch (DateTimeException e)
        {
            System.out.println("Problemas, tu problema a sido este " + e.getMessage()+" " +e.getCause() + " en resumen has puesto mal el formato");
        }

        catch (Exception e) {
            System.out.println("problemas");

        }


    }
}






