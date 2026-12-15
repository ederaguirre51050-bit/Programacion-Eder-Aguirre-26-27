//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.swing.*;

static  Scanner dc = new Scanner(System.in);
void main() {
int capAl = registrarNumAl();
    Alumnos[] agenda = new Alumnos[capAl];

    registrarAlumnos(agenda);

    for (Alumnos x : agenda){
        JOptionPane.showMessageDialog(null,x.toString());
    }

}
public static void registrarAlumnos( Alumnos[] agenda){
    
  for (int x = 0; x < agenda.length ; x++) {
      int codigo = Integer.parseInt(JOptionPane.showInputDialog(null, "Dime el codigo del alumno"));
      String nombre = JOptionPane.showInputDialog(null, "Dime el nombre del alumno");
      String domicilio = JOptionPane.showInputDialog(null, "Dime la direccion de un alumno");
      int numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Dime el telefono del alumno"));
  agenda[x] = new Alumnos(codigo,nombre,domicilio,numero);
  }
}
public static int registrarNumAl(){
    return Integer.parseInt(JOptionPane.showInputDialog(null,"Dime el numero de alumnos que vas a registrar"));
}
