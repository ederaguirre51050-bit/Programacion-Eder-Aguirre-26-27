import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int respuesta;
        System.out.printf("Que nota has sacado? del 1 al 10");
        Scanner sc = new Scanner(System.in);
        respuesta = sc.nextInt();
        switch (respuesta)
        {
            case 1,2,3:
                System.out.println("muy deficiente");
                break;
            case 4:
                System.out.println("Insuficiente");
                break;
            case 5:
                System.out.println("suficiente");
                break;
            case 6:
                System.out.println("bien");
                break;
            case 7,8:
                System.out.println("notable");
                break;
            case 9,10:
                System.out.println("sobresaliente");
                break;

            default:
                System.out.println("has puesto una nota que no esta entre el 1 o 10");



        }

        
    }
}