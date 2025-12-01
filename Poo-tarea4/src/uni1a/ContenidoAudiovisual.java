package uni1a;

public abstract class ContenidoAudiovisual implements IContenidoVisualizable, IContenidoPersistible {
    private static int contador = 0;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;
    private int id;

    public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.id = ++contador;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public int getDuracionEnMinutos() { return duracionEnMinutos; }
    public String getGenero() { return genero; }
    public int getId() { return id; }

    // Setters
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDuracionEnMinutos(int duracion) { this.duracionEnMinutos = duracion; }
    public void setGenero(String genero) { this.genero = genero; }

    // Método protegido para reutilización (OCP)
    protected void mostrarInformacionBase() {
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());
    }

    // Implementación por defecto de toCSV() (OCP)
    @Override
    public String toCSV() {
        return getId() + "," + getTitulo() + "," + getDuracionEnMinutos() + "," + getGenero();
    }

    // Método abstracto que deben implementar las subclases
    public abstract void mostrarDetalles();
}