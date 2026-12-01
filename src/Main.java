import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static String[] asignarutasValidas = {"PROG", "LM", "ED", "BD", "ING", "IPE1", "DIGI", "SOS"};
        static ArrayList<String> alumnos = new ArrayList<>();
        static Scanner dc = new Scanner(System.in);

        void main() {
            preguntarSiRegistrarAlumnos();
        }
        public static void registrarAlumnos(){
            boolean comprobador = false;
            do {
                try {
                    System.out.println("Nombre y apellidos del alumno");
                    String respuestaAl = dc.nextLine();
                    respuestaAl.toUpperCase(Locale.ROOT);
                    Pattern pat = Pattern.compile("^[A-Z][a-z]+ [A-Z][a-z]+ [A-Z][a-z]+$");
                    Matcher mat = pat.matcher(respuestaAl);
                    if (!mat.matches()){
                        throw new Exception("Tienes que poner la primera letra del nombre y los 2 apellidos en mayusculas y separados en minusculas");
                    }
                    else {
                        alumnos.add(respuestaAl);
                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }while (!comprobador);
        }
        public static void preguntarSiRegistrarAlumnos() {
            boolean comprobador = false;
            do {
                try {
                    int seleccion = JOptionPane.showOptionDialog(null, "¿Quieres registrar un alumno?", "Menu", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{"Si", "No"}, "Si");
                    if (seleccion == -1) {
                        throw new Exception("Si quieres salir pulsa no");
                    } else {
                        if (seleccion == 0) {
                            registrarAlumnos();
                        } else {
                            comprobador = true;
                        }
                    }

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }


            } while (!comprobador);
        }