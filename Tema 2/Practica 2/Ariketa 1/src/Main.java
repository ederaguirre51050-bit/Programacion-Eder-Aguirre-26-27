import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public  static void vocales (String hola){
        int contador = 0;
        int limite = hola.length() -1;
            for (int x=0; x <= limite ;x++)
                switch (hola.charAt(x)){
                case 'a','A','e','E','i','I','o','O','u','U' -> contador = contador+1;

                }


        System.out.println("tu numero es, " + contador);


    }
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        System.out.println("dime una frase");
        String hola = sc.next();
     vocales(hola);




    }
}