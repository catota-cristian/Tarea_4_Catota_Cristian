package uni1a;

import java.util.ArrayList;
import java.util.List;

public class AudiovisualController {
    private List<ContenidoAudiovisual> contenidos;
    private List<actor> actores;
    private List<Investigador> investigadores;
    private AudiovisualView vista;
    private FileManager fileManager;
    
    public AudiovisualController() {
        this.contenidos = new ArrayList<>();
        this.actores = new ArrayList<>();
        this.investigadores = new ArrayList<>();
        this.vista = new AudiovisualView();
        this.fileManager = new FileManager();
        
        // Cargar datos iniciales
        cargarDatosIniciales();
    }
    
    // ========== MÉTODO PRINCIPAL DEL CONTROLADOR ==========
    
    public void ejecutar() {
        boolean ejecutando = true;
        
        while (ejecutando) {
            vista.mostrarMenuPrincipal();
            int opcion = vista.leerOpcion();
            
            switch (opcion) {
                case 1:
                    mostrarTodosContenidos();
                    break;
                case 2:
                    mostrarActores();
                    break;
                case 3:
                    mostrarInvestigadores();
                    break;
                case 4:
                    agregarNuevoContenido();
                    break;
                case 5:
                    guardarDatos();
                    break;
                case 6:
                    ejecutando = false;
                    vista.mostrarExito("¡Hasta pronto!");
                    break;
                default:
                    vista.mostrarError("Opción inválida");
            }
        }
    }
    
    // ========== MÉTODOS DE CARGA DE DATOS ==========
    
    private void cargarDatosIniciales() {
        try {
            vista.mostrarMensaje("=== CARGANDO DATOS INICIALES ===");
            this.contenidos = fileManager.cargarTodosContenidos();
            
            // Cargar películas y documentales para las relaciones
            List<Pelicula> peliculas = filtrarPorTipo(contenidos, Pelicula.class);
            List<Documental> documentales = filtrarPorTipo(contenidos, Documental.class);
            
            this.actores = fileManager.cargarActores(peliculas);
            this.investigadores = fileManager.cargarInvestigadores(documentales);
            
            vista.mostrarExito("Datos cargados exitosamente");
            vista.mostrarResumen(contenidos.size(), actores.size(), investigadores.size());
            
        } catch (Exception e) {
            vista.mostrarError("Error cargando datos: " + e.getMessage());
        }
    }
    
    // ========== MÉTODOS DE VISUALIZACIÓN ==========
    
    private void mostrarTodosContenidos() {
        vista.mostrarTodosContenidos(contenidos);
    }
    
    private void mostrarActores() {
        vista.mostrarActores(actores);
    }
    
    private void mostrarInvestigadores() {
        vista.mostrarInvestigadores(investigadores);
    }
    
    // ========== MÉTODOS DE GESTIÓN DE DATOS ==========
    
    private void agregarNuevoContenido() {
        int tipo = vista.mostrarMenuTipoContenido();
        ContenidoAudiovisual nuevoContenido = null;
        
        try {
            switch (tipo) {
                case 1:
                    nuevoContenido = vista.leerDatosPelicula();
                    break;
                case 2:
                    nuevoContenido = vista.leerDatosSerie();
                    break;
                case 3:
                    nuevoContenido = vista.leerDatosDocumental();
                    break;
                case 4:
                    nuevoContenido = vista.leerDatosVideojuego();
                    break;
                case 5:
                    nuevoContenido = vista.leerDatosExperienciaVirtual();
                    break;
                default:
                    vista.mostrarError("Tipo de contenido inválido");
                    return;
            }
            
            if (nuevoContenido != null) {
                contenidos.add(nuevoContenido);
                vista.mostrarExito("Contenido agregado exitosamente: " + nuevoContenido.getTitulo());
            }
            
        } catch (Exception e) {
            vista.mostrarError("Error agregando contenido: " + e.getMessage());
        }
    }
    
    private void guardarDatos() {
        try {
            fileManager.guardarContenidosCSV(contenidos, "contenidos_actualizados.csv");
            vista.mostrarExito("Datos guardados en 'contenidos_actualizados.csv'");
        } catch (Exception e) {
            vista.mostrarError("Error guardando datos: " + e.getMessage());
        }
    }
    
    // ========== MÉTODOS AUXILIARES ==========
    
    @SuppressWarnings("unchecked")
    private <T> List<T> filtrarPorTipo(List<ContenidoAudiovisual> contenidos, Class<T> tipo) {
        List<T> resultado = new ArrayList<>();
        for (ContenidoAudiovisual contenido : contenidos) {
            if (tipo.isInstance(contenido)) {
                resultado.add((T) contenido);
            }
        }
        return resultado;
    }
    
    // ========== GETTERS PARA PRUEBAS ==========
    
    public List<ContenidoAudiovisual> getContenidos() {
        return new ArrayList<>(contenidos);
    }
    
    public List<actor> getActores() {
        return new ArrayList<>(actores);
    }
    
    public List<Investigador> getInvestigadores() {
        return new ArrayList<>(investigadores);
    }
}