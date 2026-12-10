//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner dc = new Scanner(System.in);    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    try {
        boolean encontrado = false;
        String[] meses = {"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};
        System.out.println("Pon un mes");
        String elegirmesdc = dc.next();
        elegirmesdc = elegirmesdc.toLowerCase(Locale.ROOT);
        for (int x = 0; x < meses.length; x++) {
            if (elegirmesdc.equals(meses[x])) {
                encontrado = true;

            }
        }
        if (encontrado) {
            System.out.println("el mes coincide");
        } else {
            throw new Exception();
        }

    } catch (Exception e) {
        System.out.println("Error");
    }
}


