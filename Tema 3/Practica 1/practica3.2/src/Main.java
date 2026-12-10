//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Scanner dc = new Scanner(System.in);
    char[] abcdario = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'ñ', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    System.out.println("Dime una frase");
    String frase = dc.nextLine();
    frase = frase.toLowerCase();
    int contador = 0;
    for (int x = 0; x < abcdario.length; x++) {
        contador = 0;
        for (int j = 0; j < frase.length(); j++) {
            if (frase.charAt(j) == abcdario[x]) {
                contador++;

            }
        }
        if (contador >= 1) {
            System.out.println("La letra " + abcdario[x] + " aparece " + contador);
        }
    }
}
