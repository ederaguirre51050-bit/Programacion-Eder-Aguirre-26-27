import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("MM/yyyy/dd");
        String fecha1String = JOptionPane.showInputDialog(null,"Introduce una fecha con este formato MM/YYYY/DD");
        LocalDate fecha1 = LocalDate.parse(fecha1String, formateador);
        fecha1 = fecha1.minusMonths(2);
        fecha1 = fecha1.plusYears(3);
        fecha1 = fecha1.plusDays(10);
        JOptionPane.showMessageDialog(null,"esta seria tu fecha si la tocaramos un poco " + formateador.format(fecha1));


    }
}