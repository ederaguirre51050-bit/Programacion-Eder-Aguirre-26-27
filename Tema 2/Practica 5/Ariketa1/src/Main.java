import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static boolean validador = false;
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       try {
           String codigoPostal;
           codigoPostal = preguntapostal();
           caractermax(codigoPostal);
           validadorFuncion(codigoPostal);
       }
       catch (Exception e){
           JOptionPane.showMessageDialog(null,"Error Inexperado");
       }

    }
    public static String preguntapostal () throws Exception {
         return JOptionPane.showInputDialog(null, "Dime tu codigo posta, tiene que tener 5 caracteres");

    }
    public static void caractermax (String codigoPostal) throws Exception{
        Pattern pat = Pattern.compile("^[0-9]{5}$");
        Matcher m = pat.matcher(codigoPostal);
        if (m.matches()){
            JOptionPane.showMessageDialog(null,"Valido");
            validador = true;
        }



    }
    public static void validadorFuncion (String codigoPostal) throws Exception{
        while (validador == false) {
            JOptionPane.showMessageDialog(null,"codigo no valido, vuelve a escribir");
            codigoPostal = preguntapostal();
            caractermax(codigoPostal);
        }

    }

}