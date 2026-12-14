import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
      //para que el scanner sea grafico
       int respuesta = Integer.parseInt(JOptionPane.showInputDialog(null,"Teclea un numero del 1 al 7"));
        switch (respuesta)
        {
            case 1:
                JOptionPane.showMessageDialog(null,"Tu dia de la semana seria lunes");
                break;
            case 2:
                JOptionPane.showMessageDialog(null,"Tu dia de la semana seria martes");
                break;
            case 3:
                JOptionPane.showMessageDialog(null,"Tu dia de la semana seria miercoles");
                break;
            case 4:
                JOptionPane.showMessageDialog(null,"Tu dia de la semana seria jueves");
                break;
            case 5:
                JOptionPane.showMessageDialog(null, "tu dia de la semana seria viernes");
                break;
            case 6:
                JOptionPane.showMessageDialog(null, "Tu dia de la semana seria sabado");
                break;
            case 7:
                JOptionPane.showMessageDialog(null,"tu dia de la semana seria domingo");
                break;
            default:
                JOptionPane.showMessageDialog(null,"no has puesto ninguna semana");
        }
    }
}