Scanner dc = new Scanner(System.in);

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
System.out.println("dime cuantos alumnos tienes");
int alumnos = dc.nextInt();
System.out.println("Y cuantas asignaturas");
int asignaturas = dc.nextInt();

int[][] notas = new int[alumnos][asignaturas];

for (int x = 0; x < notas.length; x++){
    for (int y = 0; y < notas[x].length; y++){
        System.out.println("Dime la nota del " + (x+ 1) + " de la asigntarua numero " + (notas[x].length + 1));
        notas[x][y] = dc.nextInt();
    }
}

System.out.println(Arrays.deepToString(notas));
}
