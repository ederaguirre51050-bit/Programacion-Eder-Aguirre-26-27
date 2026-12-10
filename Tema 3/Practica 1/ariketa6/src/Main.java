static Scanner dc = new Scanner(System.in);
static int numeroComparador = 10000;

void main() {
    int[] codigos = {10, 23, 30, 37, 55, 65, 135, 256, 526, 663};
    int[] cantidades = new int[10];

    for (int x = 0; x < cantidades.length; x++) {
        System.out.println("Dime que cantidad tiene este codigo del producto " + codigos[x]);
        cantidades[x] = dc.nextInt();
    }
    for (int x = 0; x < cantidades.length; x++) {
        System.out.println("codigo " + codigos[x] + " cantidad " + cantidades[x]);
    }
    for (int x = 0; x < cantidades.length; x++) {
        if (cantidades[x] < numeroComparador) {
            cantidades[x] = cantidades[0];
            numeroComparador = cantidades[0];
            codigos[x] = codigos[0];
        } else {
            cantidades[x] = cantidades[1];
            numeroComparador = cantidades[1];
            codigos[x] = codigos[1];
        }
    }
    for (int x = 0; x < cantidades.length; x++) {
        System.out.println("codigo " + codigos[x] + " cantidad " + cantidades[x]);
    }

}
