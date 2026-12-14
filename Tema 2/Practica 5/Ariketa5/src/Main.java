import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static boolean comprobador = false;

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        try {
            String numTarjeta = preguntar();
            validador(numTarjeta);
            funcionComprobador(numTarjeta);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ha habiedo un error inexperado" + e.getCause() + e.getMessage());
        }
    }

    public static String preguntar() throws Exception {
        try {

        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(null, "Has cerrado el programa");
            comprobador = true;
        }
        return JOptionPane.showInputDialog(null, "dime tu numero de tarjeta de credito");


    }

    public static void validador(String numTarjeta) throws Exception {
        try {
            Pattern m = Pattern.compile("^[1-9]{4}-[1-9]{4}-[1-9]{4}-[1-9]{4}$|^[1-9]{4} [1-9]{4} [1-9]{4} [1-9]{4}$|^[1-9]{16}$");
            Matcher modo1 = m.matcher(numTarjeta);

            if (modo1.matches()) {

                JOptionPane.showMessageDialog(null, "El codigo es correcto");
                comprobador = true;
            }
        }catch (NullPointerException e){
            JOptionPane.showMessageDialog(null, "Has cerrado el programa");
            comprobador = true;

        }
    }
        public static void funcionComprobador(String numtarjeta)throws Exception{
try {

    while (comprobador == false) {
        JOptionPane.showMessageDialog(null, "el codifo puesto es incorrecto o no valido, vuelve a insertar");
        numtarjeta = preguntar();
        validador(numtarjeta);
    }
}catch (NullPointerException e){
    JOptionPane.showMessageDialog(null, "Has cerrado el programa");
    comprobador = true;
}
        }

    }



