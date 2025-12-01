package uni1a;

public class SerieDeTV extends ContenidoAudiovisual {
    private int cantidadTemporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int cantidadTemporadas) {
        super(titulo, duracionEnMinutos, genero);
        this.cantidadTemporadas = cantidadTemporadas;
    }

    public int getTemporadas() { return cantidadTemporadas; }
    public void setTemporadas(int cantidadTemporadas) { this.cantidadTemporadas = cantidadTemporadas; }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la serie de TV:");
        mostrarInformacionBase();
        System.out.println("Temporadas: " + cantidadTemporadas);
        System.out.println();
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + cantidadTemporadas + ",SERIE";
    }
}