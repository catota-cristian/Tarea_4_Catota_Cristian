package uni1a;
import java.util.ArrayList;
import java.util.List;

public class Investigador {
    private String nombre;
    private String especialidad;
    private List<Documental> documentales;

    public Investigador(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.documentales = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }

    public void agregarDocumental(Documental doc) {
        documentales.add(doc);
    }

    public void mostrarInfo() {
        System.out.println("Investigador: " + nombre + " (" + especialidad + ")");
        System.out.println("Ha colaborado en los siguientes documentales:");
        for (Documental d : documentales) {
            System.out.println(" - " + d.getTitulo());
        }
        System.out.println();
    }
}