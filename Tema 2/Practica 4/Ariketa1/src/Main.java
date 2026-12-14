import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int num1;
    static int num2;
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


//InputMismatchException,ArithmeticException

        try {

            introduce();
            division();
            raiz();
        }
        catch (InputMismatchException e){
            System.out.println("no puedes dividir entre 0 " + e.getClass()+" " + e.getCause());
        }
        catch (ArithmeticException e){
            System.out.println("Tienes que elegir un numero " + e.getClass() + " " + e.getCause());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }



    public static void introduce() throws ArithmeticException
    {
        Scanner dc = new Scanner(System.in);
        System.out.println("Introduce 2 numeros");
        num1 = dc.nextInt();
        num2 = dc.nextInt();

    }
    public static void division() throws InputMismatchException {
        int num3 = (num1 / num2);
         System.out.println("es la division de 2 numeros " + num3);
    }
    public static void raiz() throws Exception {
        //Math.sqrt es para sacar la raiz cuadrada


            Double num4 = Math.sqrt(num1);
            Double num5 = Math.sqrt(num2);

            if (num4.isNaN())
                throw new Exception("No se puede sacar la raíz cuadrada de un numero negativo");
            System.out.println("La raiz cuadrada del numero 1 es " + Math.sqrt(num1));
            if (num5.isNaN())
                throw new Exception();
            System.out.println("La raiz cuadrada del numero 2 es " + Math.sqrt(num2));
        }


    }



