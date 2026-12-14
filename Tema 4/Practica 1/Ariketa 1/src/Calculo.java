public class Calculo {
   public double variable;
    public static double pi = Math.PI;
    public static double resultadoFinal;

    public Calculo(double variable) {
        this.variable = variable;
    }

    public void longitud(){
        resultadoFinal = (2 * pi * variable);
        System.out.println(resultadoFinal);

    }

    public void area(){
        resultadoFinal = (pi * variable * variable);
        System.out.println(resultadoFinal);

    }

    public void volumen(){
        resultadoFinal = (4 * pi * variable * variable * variable /3);
        System.out.println(resultadoFinal);

    }


}

