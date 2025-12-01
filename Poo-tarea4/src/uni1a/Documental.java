package uni1a;

public class Documental extends ContenidoAudiovisual {
    private String tema;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del documental:");
        mostrarInformacionBase();
        System.out.println("Tema: " + tema);
        System.out.println();
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + tema + ",DOCUMENTAL";
    }
}