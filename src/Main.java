enum Roles {
    portero, defensa, delantero, centrocampista
}

static EnumSet<Roles> roles = EnumSet.allOf(Roles.class);
static Scanner dc = new Scanner(System.in);
static Set<String> delanteros = new HashSet<>();
static Set<String> porteros = new HashSet<>();
static Set<String> defensa = new HashSet<>();
static Set<String> centroCampista = new HashSet<>();

void main() {


}

public static void registrarJugador() {
    System.out.println("De que rol es el jugador que vas a añadir?");
    String rolString = dc.next().toLowerCase();
    if (roles.contains(rolString)) {
        switch (rolString){
            case "delantero": registrarDelantero(rolString);
            break;
            case "defensa":
                break;
            case "centrocampista":
                break;
            case "portero":
                break;
            default: Syste
        }
    }


}

public static void registrarDelantero(String rolString) {
    boolean comprobador = false;

    do {
        try {
            System.out.println("Como se llama el jugador?");
            String jugadorDelantero = dc.next();
            Pattern pat = Pattern.compile("^[A-Z][a-z]+$");
            Matcher mat = pat.matcher(jugadorDelantero);
            if (!mat.matches()){
                throw new Exception("Tiene que ser solo un nombre y la primera en mayusculas");
            }
            else {
                comprobador = true;
            }
            try {
                boolean comprobadorSet = delanteros.add(jugadorDelantero);
                if (!comprobadorSet){
                    throw new Exception("El jugador no ha sido registrado debido a que no pueden estar repetidos");
                }
                else {
                    System.out.println("jugador registrado");
                }

            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }while (!comprobador);
}