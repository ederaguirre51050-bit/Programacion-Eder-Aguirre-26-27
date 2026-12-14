import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int numGrande;
        int numPequeño;
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        JOptionPane.showMessageDialog(null,"dime 3 nummeros");
        int num1 = Integer.parseInt(JOptionPane.showInputDialog(null,"dime 1 numeros"));
        int num2 = Integer.parseInt(JOptionPane.showInputDialog(null,"dime 1 numeros"));
        int num3 = Integer.parseInt(JOptionPane.showInputDialog(null,"dime 1 numeros"));
        if (num1 > num2 && num1 > num3)
        {
        numGrande = num1;
        }
         else
             if (num2 > num1 && num2 > num3)
            {
            numGrande = num2;

            }
            else
                numGrande = num3;
        if (num1 < num2 && num1 < num3)
        {
        numPequeño = num1;
        }
        else
            if (num2 < num1 && num2 < num3)
            {
                numPequeño = num2;
            }
            else
                numPequeño = num3;
        JOptionPane.showMessageDialog(null,"el numero mas grande es " + numGrande + " y el numero mas pequeño es " + numPequeño);
        }

    }
