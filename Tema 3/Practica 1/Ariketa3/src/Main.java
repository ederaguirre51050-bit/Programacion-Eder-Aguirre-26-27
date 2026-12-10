//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    char[] listaLetras = {'A','B','C','D','E','F','G','H','I','J','K','M','N','Ñ','O','P','Q','R','S','T','U','W','X','Y','Z'};
    System.out.println("Dime un un numero entre un 1 y 26 si quieres salir pon 0");
    boolean comprobador = false;
    StringBuilder stringLista = new StringBuilder();
    do {
    try {
        Scanner dc = new Scanner(System.in);
        int numDeLista = dc.nextInt();
        numDeLista = numDeLista -1;
        if (numDeLista == -1){
            comprobador = true;
        }
        else {
            if (numDeLista > 0){
                stringLista.append(listaLetras[numDeLista]);

            }else {
                throw new Exception("No puede ser menor que 0");
            }
        }
System.out.println("Pon otro numero si quieres");
    }
    catch (ArrayIndexOutOfBoundsException e){
        System.out.println("no puede ser mayor ni menor que -1 ni mayor que 26");
    }
    catch (NumberFormatException e){
        System.out.println("tienes que poner un numero");
    }
    catch (Exception e){
        System.out.println(e.getMessage());
    }
    }while (!comprobador);
    System.out.println(stringLista);

}
