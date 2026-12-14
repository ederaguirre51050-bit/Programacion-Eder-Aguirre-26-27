import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        byte num1;
        byte num2;
        Scanner sc = new Scanner(System.in);
    System.out.println("Dime dos numeros porfavor");
        num1 = sc.nextByte();
        num2 = sc.nextByte();
        System.out.println("tu numero es " + (num1 + num2));
    }
}