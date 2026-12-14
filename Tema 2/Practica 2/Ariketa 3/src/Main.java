import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static String  frase;
    static char letras;
    static int contador;
    static StringBuilder convertido;

    public static void main(String[] args) {

    frase();
 convertidor();
 letra();
    contadorDeLetras();
    fraseFinal();


    }
    private  static void frase()
    {
        frase = JOptionPane.showInputDialog(null, "Dime una frase");
    }
    public static void convertidor(){
         convertido = new StringBuilder(frase);
    }
    public static void contadorDeLetras (){
        int limite = convertido.length();

        for (int x = 0 ;x < limite; x++){

            int posicionNumerica = convertido.charAt(numeroDeCaracter);
            if (posicionNumerica != - 1){
                contador ++;
                convertido.deleteCharAt(numeroDeCaracter);
            }

        }
    }
    public static void letra(){
        letras = JOptionPane.showInputDialog(null,"dime una letra que quieras que contemos").charAt(0);
    }
    public static void fraseFinal()
    {
        JOptionPane.showMessageDialog(null,"tu frase es " + frase + "y tu letra es " + letras + "y aparece esta cantidad de veces " +  contador);
    }

}