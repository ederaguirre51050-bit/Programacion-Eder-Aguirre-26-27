import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static void berreketa(int base, int exponente){
        int contador=1;
        do {
            base = (base*base);
            contador ++;
        }
        while (contador < exponente);
        JOptionPane.showMessageDialog(null,"Tu numero exponencial es " + base);
    }
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        int base = Integer.parseInt(JOptionPane.showInputDialog(null,"Escribe la base de im numero"));
        int exponente = Integer.parseInt(JOptionPane.showInputDialog(null,"Escribe el exponente de ese numero"));
        berreketa(base, exponente);
    }
}