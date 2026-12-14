import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        System.out.println("Hola, dime dos fechas de este formato YYYY/MM/DD");
        Scanner dc = new Scanner(System.in);
        String stringFecha1 = dc.nextLine();
        LocalDate fecha1 = LocalDate.parse(stringFecha1,formateador);
        String stringFecha2 = dc.nextLine();
        LocalDate fecha2 = LocalDate.parse(stringFecha2,formateador);
        if (fecha1.isEqual(fecha2))
        System.out.println("Tus fechas son iguales");
        else {
            if (fecha1.isBefore(fecha2))
                System.out.println("Esta fecha " + fecha1 + " es mas temprana que esta otra fecha " + fecha2);
            else
                System.out.println("Esta fecha" + fecha1 + " es mas lejana que esta otra fecha " + fecha2);
        }

    }
}