import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static Scanner dc = new Scanner(System.in);
        static Queue<LocalDate> fechasDeCaducidad = new LinkedList<>();
        static Queue<String> nombreDeProducto = new LinkedList<>();

        void main() {
            boolean confirmador = true;
            do {
                int seleccion = JOptionPane.showOptionDialog(null, "Quieres registrar un nuevo articulo", "Selecciona una opcion", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"Si", "No"}, "Si");
                if (seleccion == -1) {
                    JOptionPane.showMessageDialog(null, "Has seleccionado la opcion del no");
                }
                if (seleccion == 0) {
                    pedirFecha();
                    do {
                        confirmador = confirmarparafuncion(confirmador);
                    } while (confirmador);
                }
                fechaDeCaducidad();
                confirmador = confirmarparafuncion(confirmador);

            } while (confirmador);

            fechaDeCaducidad();


        }

        public static void pedirFecha() {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            String respuesta = JOptionPane.showInputDialog(null, "Dime una fecha con este formato yyyy/MM/dd");
            LocalDate fecha = LocalDate.parse(respuesta, formato);
            fechasDeCaducidad.add(fecha);
            pedirNombre();
        }

        public static void pedirNombre() {
            String respuesta = JOptionPane.showInputDialog(null, "Dime el nombre del producto");
            nombreDeProducto.add(respuesta);
        }

        public static void fechaDeCaducidad() {
            boolean confirmador = true;
            do {
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy/MM/dd");
                String respuesta = JOptionPane.showInputDialog(null, "Dime que fecha estamos para quitar los articulos caducados yyyy/MM/dd");
                LocalDate fecha = LocalDate.parse(respuesta, formato);
                while (!fechasDeCaducidad.isEmpty() && fecha.isAfter(fechasDeCaducidad.element())) {
                    fechasDeCaducidad.poll();
                    nombreDeProducto.poll();
                }
                confirmador = confirmarparafuncion1(confirmador);
            } while (confirmador);
            JOptionPane.showMessageDialog(null, nombreDeProducto + "\n" + fechasDeCaducidad);
        }

        public static boolean confirmarparafuncion(boolean confirmador) {
            int seleccion = JOptionPane.showOptionDialog(null, "Quieres meter algo mas?", "Selecciona una opcion", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"Si", "No"}, "Si");
            if (seleccion == -1) {
                JOptionPane.showMessageDialog(null, "Has seleccionado la opcion del no");
            }
            if (seleccion == 0) {
                confirmador = true;
                pedirFecha();
            } else {
                confirmador = false;

            }
            return confirmador;
        }

        public static boolean confirmarparafuncion1(boolean confirmador) {
            int seleccion = JOptionPane.showOptionDialog(null, "Quieres comprobar otra fecha?", "Selecciona una opcion", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"Si", "No"}, "Si");
            if (seleccion == -1) {
                JOptionPane.showMessageDialog(null, "Has seleccionado la opcion del no");
            }
            if (seleccion == 0) {
                confirmador = true;
            } else {
                confirmador = false;

            }
            return confirmador;
        }