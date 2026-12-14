import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate diaDeHoy = LocalDate.now();
        Scanner dc = new Scanner(System.in);
        System.out.println("dime tu fecha de nacimiento en este formato YYYY/MM/DD");
        String stringNacimiento = dc.nextLine();
        LocalDate nacimiento = LocalDate.parse(stringNacimiento,formateador);
        Period periodo = Period.between(nacimiento,diaDeHoy);

        int edad = periodo.getYears();

        System.out.println("tu edad es " + edad);


    }
}