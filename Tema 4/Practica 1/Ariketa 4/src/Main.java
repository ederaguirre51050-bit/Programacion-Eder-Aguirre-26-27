//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

Estudio estudio1 = new Estudio("Pixar","NewYork","2020");

Pelicula pelicula1= new Pelicula("Toy Story",1995);

        pelicula1.addEstudio(estudio1);
        System.out.println("Película: " + pelicula1.getTitulo() + " (" + pelicula1.getAnno() + ")");
        System.out.println("Producida por:");
        for (Estudio e : pelicula1.getEstudios()) {
            System.out.println("- " + e.getNombre() + " (" + e.getCiudad() + ")");
        }
    }
}