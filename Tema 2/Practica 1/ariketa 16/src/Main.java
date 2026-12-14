import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void numerosAlCubo(int cuadrado) {
        int suma = 1;
        int impar = 0;
        int contador = 0;
        do {
        impar = impar + suma;
        suma= suma + 2;

        contador++;

    }
    while (contador < cuadrado);
    JOptionPane.showMessageDialog(null,"tu numero al cuadrado es " + impar);
    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
      int cuadrado = Integer.parseInt( JOptionPane.showInputDialog(null,"dime un numero para calcular el cuadrado"));
      numerosAlCubo(cuadrado);


    }
}