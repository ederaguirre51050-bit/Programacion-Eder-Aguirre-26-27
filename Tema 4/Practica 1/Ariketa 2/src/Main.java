//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.swing.*;

void main() {
    try{
int capAl = registrarNumAl();
    Alumnos[] agenda = new Alumnos[capAl];

    registrarAlumnos(agenda);

    for (Alumnos x : agenda){
        JOptionPane.showMessageDialog(null,x.toString());
    }

}catch (Exception e){
        JOptionPane.showMessageDialog(null,e.getMessage() +" " + e.getClass() );
    }
}
public static void registrarAlumnos( Alumnos[] agenda){
    try{
    for (int x = 0; x < agenda.length ; x++) {
      int codigo = Integer.parseInt(JOptionPane.showInputDialog(null, "Dime el codigo del alumno"));
      if (codigo < 0 || codigo > 1000){
          throw new Exception("Tienes que poner un numero del 1 al 999 vuelve a repetir todo de 0 ");
      }
      String nombre = JOptionPane.showInputDialog(null, "Dime el nombre del alumno");
      Pattern pat = Pattern.compile("^[A-Z][a-z ]+$");
      Matcher mat = pat.matcher(nombre);
      if (!mat.matches()){
          throw new Exception("el primer nombre tiene que empezar con mayusculas");
      }
      String domicilio = JOptionPane.showInputDialog(null, "Dime la direccion de un alumno");
        Pattern pat1 = Pattern.compile("^[A-Z][a-z0-9áéíóúÁÉÍÓÚñÑüÜ ]+$");
        Matcher mat1 = pat1.matcher(domicilio);
        if (!mat1.matches()){
            throw new Exception("Tienes que poner bien la dirección");
        }
      int numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Dime el telefono del alumno"));

  agenda[x] = new Alumnos(codigo,nombre,domicilio,numero);
  }
    }catch (Exception e){
        JOptionPane.showMessageDialog(null,e.getMessage()+" "+e.getClass());
    }
}
public static int registrarNumAl(){
    return Integer.parseInt(JOptionPane.showInputDialog(null,"Dime el numero de alumnos que vas a registrar"));
}
