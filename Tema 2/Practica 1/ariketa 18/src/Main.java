import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static int numAleatorio(int aleatoria){
        aleatoria = (int)(Math.random()*100);
    return aleatoria;
    }
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc= new Scanner(System.in);
        int respuesta;

        System.out.println("VAMOS A JUGAR A UN JUEGUITO, ");
    System.out.println("ADIVINA CUAL ES EL NUMERIN ENTRE EL 1 Y EL 100");
    do {
        System.out.println("Dime un numerin");
        respuesta = sc.nextInt();
        if (respuesta < 0 || respuesta > 100)
            System.out.println("numero no valido repite");
    }
    while (respuesta < 0 || respuesta > 100);

    int aleatoria = 0;
    aleatoria = numAleatorio(aleatoria);

        do {
            do {
                System.out.println("Dime un numerin");
                respuesta = sc.nextInt();
                if (respuesta < 0 || respuesta > 100)
                    System.out.println("numero no valido repite");
            }
            while (respuesta < 0 || respuesta > 100);
            if (respuesta != aleatoria){
                if ( respuesta < aleatoria){
                    System.out.println("el numero es mas grande");
                }
                else {
                    System.out.println("el numero es mas pequeño");
                }
            }
            else {
                System.out.println("Felicidades has adividado tu numero es " + respuesta + " y el numero era " + aleatoria);
                break;
            }

                do {


                    System.out.println("Quieres una pista o quieres terminar ya (s si es si n si es un no) ?");
                    char pista = sc.next().charAt(0);
                    if (pista != 's' || pista !='n' )
                        JOptionPane.showMessageDialog(null,"");
                }




        }
        while (aleatoria != respuesta);


    }
}