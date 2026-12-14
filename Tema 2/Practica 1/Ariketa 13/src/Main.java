import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int media = 0;
        int respuesta = Integer.parseInt(JOptionPane.showInputDialog(null,"Cuantos alumnos soís?"));
        int edadRespuesta = 1;
        while (edadRespuesta <= respuesta)
        {
            int edad = Integer.parseInt(JOptionPane.showInputDialog(null,"cual es tu edad?"));
            media = media + edad;
            edadRespuesta ++;

        }
        JOptionPane.showMessageDialog(null,"La media de edad es " + media / respuesta);
        }

}
