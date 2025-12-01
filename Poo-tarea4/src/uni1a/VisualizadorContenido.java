package uni1a;

import java.util.List;

public class VisualizadorContenido {
    
    public void mostrarTodosContenidos(List<ContenidoAudiovisual> contenidos) {
        System.out.println("=== CONTENIDOS CARGADOS ===");
        for (IContenidoVisualizable contenido : contenidos) {
            contenido.mostrarDetalles();
        }
    }
    
    public void mostrarActores(List<actor> actores) {
        System.out.println("=== ACTORES CARGADOS ===");
        for (actor actor : actores) {
            actor.mostrarInfo();
        }
    }
    
    public void mostrarInvestigadores(List<Investigador> investigadores) {
        System.out.println("=== INVESTIGADORES CARGADOS ===");
        for (Investigador investigador : investigadores) {
            investigador.mostrarInfo();
        }
    }
    
    public void mostrarResumen(List<ContenidoAudiovisual> contenidos, 
                              List<actor> actores, 
                              List<Investigador> investigadores) {
        System.out.println("=== RESUMEN FINAL ===");
        System.out.println("- Contenidos: " + contenidos.size());
        System.out.println("- Actores: " + actores.size());
        System.out.println("- Investigadores: " + investigadores.size());
    }
}