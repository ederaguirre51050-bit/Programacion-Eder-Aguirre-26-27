import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        char sexo = ' ';
        int chicosAptos = 0;
        int chicasAptas = 0;

        for (int respuestas = 0; respuestas <= 30; respuestas++) {
            do {
                sexo = JOptionPane.showInputDialog(null, "Porfavor responde con f si eres una chica o m si eres un chico").charAt(0);
                if (sexo != 'f' && sexo != 'm')
                    JOptionPane.showMessageDialog(null, "porfavor responde con f o m");
            }
            while (sexo != 'f' && sexo != 'm');
        String nombre = JOptionPane.showInputDialog(null, "¿cual es tu nombre?");
        int edad = Integer.parseInt(JOptionPane.showInputDialog(null, "¿cuantos años tienes?"));
        float altura = Float.parseFloat(JOptionPane.showInputDialog(null, "¿cual es tu altura en metros?"));
        int peso = Integer.parseInt(JOptionPane.showInputDialog(null, "¿cuantos pesas en Kg?"));
        {
            if (sexo == 'f' && altura >= 1.60 && peso >= 60)
                chicasAptas++;
            if (sexo == 'm' && altura >= 1.70 && peso >= 70)
                chicosAptos++;
        }
    }

       JOptionPane.showMessageDialog(null, "Estos chicos son aptos " + chicosAptos +" y estas chicas son aptas " + chicasAptas );

    }
}