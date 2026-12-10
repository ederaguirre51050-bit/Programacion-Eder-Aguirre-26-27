//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner dc = new Scanner(System.in);
    char[] letras = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'ñ', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    int[] numeros = new int[letras.length];
    System.out.println("dime una frase");
    String frase = dc.nextLine();
    frase = frase.toLowerCase();
    for (int x = 0; x < frase.length(); x++) {
        char letraturno = frase.charAt(x);
        for (int j = 0; j < letras.length; j++) {
            if (letraturno == letras[j]) {
                numeros[j]++;
            }
        }
    }

    System.out.println("Respuesta");
    for (int x = 0; x < letras.length; x++) {
        if (numeros[x] > 0) {
            System.out.println("Esta letra " + letras[x] + " esta cantidad de veces " + numeros[x]);
        }
    }
}
