package uni1a;

import java.util.List;
import java.util.Scanner;

public class AudiovisualView {
    private Scanner scanner;
    
    public AudiovisualView() {
        this.scanner = new Scanner(System.in);
    }
    
    // ========== MÉTODOS DE MENÚ ==========
    
    public void mostrarMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE CONTENIDO AUDIOVISUAL ===");
        System.out.println("1. Mostrar todos los contenidos");
        System.out.println("2. Mostrar actores");
        System.out.println("3. Mostrar investigadores");
        System.out.println("4. Agregar nuevo contenido");
        System.out.println("5. Guardar datos");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    public int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Limpiar buffer
            return -1;
        }
    }
    
    // ========== MÉTODOS DE VISUALIZACIÓN ==========
    
    public void mostrarTodosContenidos(List<ContenidoAudiovisual> contenidos) {
        System.out.println("\n=== TODOS LOS CONTENIDOS ===");
        if (contenidos.isEmpty()) {
            System.out.println("No hay contenidos disponibles.");
            return;
        }
        
        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.mostrarDetalles();
        }
    }
    
    public void mostrarActores(List<actor> actores) {
        System.out.println("\n=== ACTORES ===");
        if (actores.isEmpty()) {
            System.out.println("No hay actores disponibles.");
            return;
        }
        
        for (actor actor : actores) {
            actor.mostrarInfo();
        }
    }
    
    public void mostrarInvestigadores(List<Investigador> investigadores) {
        System.out.println("\n=== INVESTIGADORES ===");
        if (investigadores.isEmpty()) {
            System.out.println("No hay investigadores disponibles.");
            return;
        }
        
        for (Investigador investigador : investigadores) {
            investigador.mostrarInfo();
        }
    }
    
    public void mostrarResumen(int contenidos, int actores, int investigadores) {
        System.out.println("\n=== RESUMEN DEL SISTEMA ===");
        System.out.println("Contenidos: " + contenidos);
        System.out.println("Actores: " + actores);
        System.out.println("Investigadores: " + investigadores);
    }
    
    // ========== MÉTODOS DE ENTRADA DE DATOS ==========
    
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
    public String leerCadena(String mensaje) {
        System.out.print(mensaje);
        scanner.nextLine(); // Limpiar buffer
        return scanner.nextLine();
    }
    
    public int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Limpiar buffer
            return -1;
        }
    }
    
    // ========== MÉTODOS PARA AGREGAR CONTENIDO ==========
    
    public int mostrarMenuTipoContenido() {
        System.out.println("\n=== TIPO DE CONTENIDO ===");
        System.out.println("1. Película");
        System.out.println("2. Serie de TV");
        System.out.println("3. Documental");
        System.out.println("4. Videojuego Interactivo");
        System.out.println("5. Experiencia Virtual");
        System.out.print("Seleccione el tipo: ");
        return leerOpcion();
    }
    
    public Pelicula leerDatosPelicula() {
        System.out.println("\n=== NUEVA PELÍCULA ===");
        String titulo = leerCadena("Título: ");
        int duracion = leerEntero("Duración (minutos): ");
        String genero = leerCadena("Género: ");
        String estudio = leerCadena("Estudio: ");
        
        return new Pelicula(titulo, duracion, genero, estudio);
    }
    
    public SerieDeTV leerDatosSerie() {
        System.out.println("\n=== NUEVA SERIE ===");
        String titulo = leerCadena("Título: ");
        int duracion = leerEntero("Duración por episodio (minutos): ");
        String genero = leerCadena("Género: ");
        int temporadas = leerEntero("Temporadas: ");
        
        return new SerieDeTV(titulo, duracion, genero, temporadas);
    }
    
    public Documental leerDatosDocumental() {
        System.out.println("\n=== NUEVO DOCUMENTAL ===");
        String titulo = leerCadena("Título: ");
        int duracion = leerEntero("Duración (minutos): ");
        String genero = leerCadena("Género: ");
        String tema = leerCadena("Tema: ");
        
        return new Documental(titulo, duracion, genero, tema);
    }
    
    public VideoJuegoInteractivo leerDatosVideojuego() {
        System.out.println("\n=== NUEVO VIDEOJUEGO ===");
        String titulo = leerCadena("Título: ");
        int duracion = leerEntero("Duración estimada (minutos): ");
        String genero = leerCadena("Género: ");
        String plataforma = leerCadena("Plataforma: ");
        String dificultad = leerCadena("Nivel de dificultad: ");
        
        return new VideoJuegoInteractivo(titulo, duracion, genero, plataforma, dificultad);
    }
    
    public ExperienciaVirtual leerDatosExperienciaVirtual() {
        System.out.println("\n=== NUEVA EXPERIENCIA VIRTUAL ===");
        String titulo = leerCadena("Título: ");
        int duracion = leerEntero("Duración (minutos): ");
        String genero = leerCadena("Género: ");
        String tipoRealidad = leerCadena("Tipo de realidad (VR/AR/Mixta): ");
        String dispositivo = leerCadena("Dispositivo requerido: ");
        
        return new ExperienciaVirtual(titulo, duracion, genero, tipoRealidad, dispositivo);
    }
    
    // ========== MENSAJES DEL SISTEMA ==========
    
    public void mostrarError(String mensaje) {
        System.out.println("❌ Error: " + mensaje);
    }
    
    public void mostrarExito(String mensaje) {
        System.out.println("✅ " + mensaje);
    }
    
    public void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}