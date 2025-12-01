package uni1a;

public class VideoJuegoInteractivo extends ContenidoAudiovisual {
    private String plataforma;
    private String nivelDificultad;

    public VideoJuegoInteractivo(String titulo, int duracionEnMinutos, String genero, String plataforma, String nivelDificultad) {
        super(titulo, duracionEnMinutos, genero);
        this.plataforma = plataforma;
        this.nivelDificultad = nivelDificultad;
    }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }
    public String getNivelDificultad() { return nivelDificultad; }
    public void setNivelDificultad(String nivelDificultad) { this.nivelDificultad = nivelDificultad; }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del videojuego interactivo:");
        mostrarInformacionBase();
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Nivel de dificultad: " + nivelDificultad);
        System.out.println();
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + plataforma + "," + nivelDificultad + ",VIDEOJUEGO";
    }
}