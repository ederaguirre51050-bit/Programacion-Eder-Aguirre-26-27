import java.sql.Struct;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static StringBuilder nombre = new StringBuilder(50);
    static int unidades;
    static Double euros;
    static int iva;
    static StringBuilder facturaCom = new StringBuilder(1000);
    static double resultadoDeCompra = 0;
    static double resultadoDeCompraSin = 0;
    static double resultadoDeCompraCon = 0;
    static StringBuilder facturaComIva = new StringBuilder(1000);

    public static void main(String[] args) {

       try {
           datosDeEntradaNombre();
           repetitiva();
       }
       catch (Exception e){
           System.out.println("Problemas" + e.getMessage()+" "+ e.getCause() +" "+e.getLocalizedMessage());
       }
    }

    public static void datosDeEntradaNombre()throws Exception{
        Scanner dc = new Scanner(System.in);
        boolean controlDeNombre = false;
        do {


            System.out.println("Dime tu nombre y apellido");
            nombre.append(dc.nextLine());
            Pattern pat = Pattern.compile("^[a-zA-Z]+ [a-zA-Z]+$");
            Matcher mat = pat.matcher(nombre);
            if (mat.matches()) {
                controlDeNombre = true;
            } else {
                System.out.println("Tienes que poner nombre y apellido solo");
                nombre.delete(0, nombre.length());
            }
        }
        while (!controlDeNombre);
    }

    public static void preprararDatos()throws Exception{
        Scanner dc = new Scanner(System.in);
        System.out.println("Dime cuantas cantidades quieres");
        unidades = dc.nextInt();
        System.out.println("Y cuanto cuesta?");
        euros = dc.nextDouble();
        do {
            System.out.println("Y por ultimo, cuanto iva quieres tener entre 4,10 y 21?");
            iva = dc.nextInt();
            if (iva != 4 && iva != 10 && iva != 21) {
                System.out.println("el iba solo puede tener 3 opciones, elige una correcta");
            }
        }
        while (iva != 4 && iva != 10 && iva != 21);

    }
    public static void ecuacionFactura()throws Exception{

        resultadoDeCompra = euros * unidades;



    }
    public static void facturaInicio ()throws Exception{
        System.out.println("Nombre: " + nombre + " fecha " + LocalDate.now());
    }
    public static void facturaSinIva()throws Exception{
        resultadoDeCompraSin = resultadoDeCompra + resultadoDeCompra;
    }
    public static void ecuacionesconIva()throws Exception{
        switch (iva){
        case 4:
        resultadoDeCompraCon = resultadoDeCompra + (resultadoDeCompra * 0.04);
        break;
        case 10:
            resultadoDeCompraCon = resultadoDeCompra + (resultadoDeCompra * 0.1);
            break;
            default:
                resultadoDeCompraCon = resultadoDeCompra + (resultadoDeCompra * 0.21);
        }

    }

    public static void repetitiva()throws Exception {
        Scanner dc = new Scanner(System.in);
        String confirmacion;
        boolean confirmacionBoleana = false;
        boolean finalizar = false;
        do {
            facturaSinIva();
            preprararDatos();
            ecuacionFactura();
            ecuacionesconIva();
            facturaCom.append(euros +"x"+unidades + "= "+ resultadoDeCompra +" € \n");
            facturaComIva.append(iva + "% de " + resultadoDeCompra +" = " + resultadoDeCompraCon +" € \n" );
            do {
                System.out.println("Quieres terminar con la lista?(Si o No)");
                confirmacion = dc.nextLine();
                Pattern patconsi = Pattern.compile("^[S-s]i$");
                Pattern patconno = Pattern.compile("^[N-n]o$");
                Matcher matconsi = patconsi.matcher(confirmacion);
                Matcher matconno = patconno.matcher(confirmacion);
                if (matconno.matches() || matconsi.matches())
                    confirmacionBoleana = true;
                else {
                    System.out.println("porfavor pon solo si o no");
                }
            }
            while (!confirmacionBoleana);
            confirmacion = confirmacion.toLowerCase();
            if (confirmacion.charAt(0) == 's')
                finalizar = true;
        }
        while (!finalizar);
        facturaInicio();
        System.out.println(facturaCom +"\n" + facturaComIva);
    }
}



