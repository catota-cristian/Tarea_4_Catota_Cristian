package uni1a;

public class ExperienciaVirtual extends ContenidoAudiovisual {
    private String tipoRealidad;
    private String dispositivoRequerido;

    public ExperienciaVirtual(String titulo, int duracionEnMinutos, String genero, String tipoRealidad, String dispositivoRequerido) {
        super(titulo, duracionEnMinutos, genero);
        this.tipoRealidad = tipoRealidad;
        this.dispositivoRequerido = dispositivoRequerido;
    }

    public String getTipoRealidad() { return tipoRealidad; }
    public void setTipoRealidad(String tipoRealidad) { this.tipoRealidad = tipoRealidad; }
    public String getDispositivo() { return dispositivoRequerido; }
    public void setDispositivo(String dispositivoRequerido) { this.dispositivoRequerido = dispositivoRequerido; }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la experiencia virtual:");
        mostrarInformacionBase();
        System.out.println("Tipo de realidad: " + tipoRealidad);
        System.out.println("Dispositivo requerido: " + dispositivoRequerido);
        System.out.println();
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + tipoRealidad + "," + dispositivoRequerido + ",EXPERIENCIA_VIRTUAL";
    }
}