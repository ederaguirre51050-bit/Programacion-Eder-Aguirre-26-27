import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static Deque<String> deque = new ArrayDeque<>();

        void main() {
            menu();
        }

        static void menu() {
            boolean comprobador = true;
            do {
                try {
                    int seleccion = JOptionPane.showOptionDialog(null, "Que quieres hacer ahora", "Selecciona una opcion", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"Añadir un libro a la pila", "Consultar el libro en la parte superior", "Retirar el libro en la parte superior", "Mostrar todos los libros en la pila", "Verificar si la pila está vacía", "Salir del programa"}, ("Añadir un libro a la pila"));
                    if (seleccion != -1) {
                        JOptionPane.showMessageDialog(null, "La opcion seleccionada es " + (seleccion + 1));
                        comprobador = true;
                        switch (seleccion){
                            case 0:añadirLibro();
                            break;
                        }
                    } else {
                        throw new Exception("Para salir del programa tienes que darle a salir");
                    }
                } catch (Exception e){
                    comprobador = false;
                    JOptionPane.showMessageDialog(null,"Problemas " + e.getMessage() + " " +  e.getClass());
                }
            } while (!comprobador);
        }
        static void añadirLibro (){
            String libro = JOptionPane.showInputDialog(null,"Dime el nombre de un libro que quieras añadir");
            deque.addLast(libro);
        }