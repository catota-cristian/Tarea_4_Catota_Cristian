package uni1a;
import java.util.ArrayList;
import java.util.List;

public class actor { // Cambiado a PascalCase
    private String nombre;
    private int edad;
    private List<Pelicula> peliculas;

    public actor(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.peliculas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    public void mostrarInfo() {
        System.out.println("Actor: " + nombre + " (" + edad + " años)");
        System.out.println("Participa en las siguientes películas:");
        for (Pelicula p : peliculas) {
            System.out.println(" - " + p.getTitulo());
        }
        System.out.println();
    }
}