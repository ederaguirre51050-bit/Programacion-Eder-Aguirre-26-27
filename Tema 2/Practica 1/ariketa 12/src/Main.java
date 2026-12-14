import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       int numPreguntas = 0;
       int notas;
       int aprobados = 0;
        System.out.println("Cuantos soís?");
        Scanner sc = new Scanner(System.in);
         int numAlumnos = sc.nextInt();
         do
         {
             System.out.println("que nota has sacado?");
             notas = sc.nextInt();
             if (notas >= 6)
                 aprobados = aprobados + 1;
            numPreguntas = numPreguntas + 1;
         }
         while (numPreguntas < numAlumnos);

         System.out.println("estos alumnos han aprobado " + aprobados);
    }
}