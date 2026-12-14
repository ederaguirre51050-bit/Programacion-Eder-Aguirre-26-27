import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static StringBuilder nombreFinal = new StringBuilder(100);
    public static void main(String[] args) {

    repetitiva();
    }
    public static void repetitiva(){

        for (int x =1;x<=1;x++){
            StringBuilder nombrenuevo = nombreNuevoFuncion();
            repetitivaDeLetras(nombrenuevo);

            nombrenuevo.delete(0,nombrenuevo.length());
        }
        System.out.println(nombreFinal);
    }

    public static void repetitivaDeLetras(StringBuilder nombreNuevo){
        StringBuilder nombrepro = new StringBuilder(100);
        if (nombrepro.length() < nombreNuevo.length()){
            nombrepro.delete(0,nombrepro.length());
            nombreFinal.append(nombreNuevo);
        }



    }
    public static StringBuilder nombreNuevoFuncion(){

        StringBuilder nombreNuevo1 = new StringBuilder(100);
        int x=0;
        do {
            Scanner dc = new Scanner(System.in);
            nombreNuevo1.append(dc.nextLine());
            Pattern pat = Pattern.compile("^[A-Za-züÜáéíóúÁÉÍÓÚñÑ]+$");
            Matcher mat = pat.matcher(nombreNuevo1);
            if (mat.matches()) {
                x = x + 1;
            }
            else {
                System.out.println("Has puesto mal el nombre, vuelve a colocarlo");
            }
        }
        while (x==0);
        return nombreNuevo1;

    }

    }
