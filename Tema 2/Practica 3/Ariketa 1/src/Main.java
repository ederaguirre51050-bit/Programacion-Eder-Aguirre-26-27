import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static LocalDate fecha = LocalDate.now();
    private static void formatoDefault(){
        System.out.println(fecha);
    }
    private static void formatoInverso(){
        DateTimeFormatter formato1= DateTimeFormatter.ofPattern("dd/MM/YYYY");
        System.out.println(fecha.format(formato1));

    }
    private static void formatoMesLetra(){
        DateTimeFormatter formato2= DateTimeFormatter.ofPattern("MMM dd, yyyy");
        System.out.println(fecha.format(formato2));

    }
    public static void main(String[] args) {
        formatoDefault();
        formatoInverso();
        formatoMesLetra();



    }
}