import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

         long tiempoConsumido;
         double coste = 1;
         long factura300 = 300;
         long factura500= 500;
        tiempoConsumido = Integer.parseInt(JOptionPane.showInputDialog(null,"cuantos minutos has usado este servicio"));
         if (tiempoConsumido <= factura300)
             coste = tiempoConsumido * 0.4;
         if (tiempoConsumido > 300 && tiempoConsumido < 500)
             coste = tiempoConsumido * 0.3;
         if (tiempoConsumido >= 500 && tiempoConsumido < 800)
             coste = (0.3*tiempoConsumido) + (0.2*(tiempoConsumido - factura500));
         if (tiempoConsumido >= 800)
             coste = ((0.3*tiempoConsumido) + (0.2*(tiempoConsumido - factura500)) * ((1.25)/100));
         JOptionPane.showMessageDialog(null,"lo que tienes que pagar es " + coste + "€");



        }
    }
