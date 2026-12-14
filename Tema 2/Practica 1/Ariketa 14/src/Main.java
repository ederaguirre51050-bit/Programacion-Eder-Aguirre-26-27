import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
         int numMayor = -1;
         int numMenor = 11;
         String alumnoMayor = " ";
         String alumnoMenor = " ";
         int nota = 0;
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 3; i++)
        {
            System.out.println("Dime tu nombre");
            String nombre = sc.nextLine();
            do {
                System.out.println("que nota has sacado? del 0 al 10");
                nota = sc.nextInt();
                if (nota > 10 || nota < 0 )
                    System.out.println("numero no valido");
            }
            while (nota > 10 || nota < 0);
            sc.nextLine();
            if (nota > numMayor)
            {
             numMayor = nota;
             alumnoMayor = nombre;
            }
            else
                if (nota < numMenor)
                    numMenor = nota;
                    alumnoMenor = nombre;

        }
        System.out.println("el alumno con mejor nota es, " + alumnoMayor + " con esta nota " + numMayor + " y el alumno con menos nota es "+ alumnoMenor+ " con esta nota " + numMenor);
        }
    }
