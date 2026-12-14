import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAmount;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static char respuesta = 'd';
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
opciones();
respuestaFun();
    }
    public static void opciones () {
        System.out.println("""
                ¿Que operacion quieres hacer?
                a) Calcular la edad de una persona
                b) Numeros pares y primos.
                c) Palindromo.
                d) Salir.
                """);

}
    public static void respuestaFun (){
    Scanner dc = new Scanner(System.in);
    boolean confirmacion = false;
    StringBuilder regRespuesta = new StringBuilder();
    do {
        try {
            regRespuesta.append(dc.nextLine());
            Pattern pat = Pattern.compile("^[abcdABCD]$");
            Matcher mat = pat.matcher(regRespuesta);

            if (mat.matches()){

                confirmacion = true;
            }
            else {
                throw new Exception();
            }

        }
        catch (Exception e){
            System.out.println("uy uy uy, las opciones posibles son a, b, c y d ");
        }

    }
    while (!confirmacion);
    respuesta  = regRespuesta.charAt(0);
    }
    public static void LeerEdad (){
        Scanner dc = new Scanner(System.in);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String nacimientoString;
        boolean confirmacionfecha = false;
        do {
            try {
                System.out.println("Dime en que dia has nacido en este formato yyyy/MM/dd");
                nacimientoString = dc.nextLine();
                LocalDate nacimiento = LocalDate.parse(nacimientoString, formato);
                confirmacionfecha = true;
                calcularEdad(nacimiento);
            }

            catch (DateTimeException e) {
                System.out.println("has puesto mal el formato de la fecha de tu cumpleaños, vuelve a ponerlo");
            }


        }
        while (!confirmacionfecha) ;

    }
    public static void calcularEdad(LocalDate nacimiento){
        LocalDate fechaDeHoyedad = LocalDate.now();
        Period periodoedad = Period.between(nacimiento,fechaDeHoyedad);
        System.out.println("esta es tu edad" +  periodoedad.getYears());
    if (nacimiento.getDayOfMonth() == fechaDeHoyedad.getDayOfMonth())
        System.out.println("0 dias para tu cumpleaños");
    else {
        if (nacimiento.getDayOfMonth() > fechaDeHoyedad.getDayOfMonth()){
            System.out.println((nacimiento.getDayOfMonth()- fechaDeHoyedad.getDayOfMonth() )+"dias para tu cumpleaños");
        }
        else
            System.out.println((fechaDeHoyedad.getDayOfMonth() - nacimiento.getDayOfMonth())+"dias para tu cumpleaños");

    }
}
}
