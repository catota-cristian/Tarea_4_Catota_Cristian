package uni1a;

public class Temporada {
    private int numero;
    private int cantidadEpisodios;
    private SerieDeTV serie;

    public Temporada(int numero, int cantidadEpisodios, SerieDeTV serie) {
        this.numero = numero;
        this.cantidadEpisodios = cantidadEpisodios;
        this.serie = serie;
    }

    public int getNumero() {
        return numero;
    }

    public int getCantidadEpisodios() {
        return cantidadEpisodios;
    }

    public void mostrarDetalles() {
        System.out.println("Temporada " + numero + " (" + cantidadEpisodios + " episodios) de la serie " + serie.getTitulo());
    }
}