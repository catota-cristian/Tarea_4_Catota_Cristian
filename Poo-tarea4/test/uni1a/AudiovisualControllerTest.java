package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

class AudiovisualControllerTest {
    
    private AudiovisualController controller;
    
    @BeforeEach
    void setUp() {
        controller = new AudiovisualController();
    }
    
    @Test
    void testInicializacionController() {
        assertNotNull(controller, "El controlador no debería ser null");
        
        List<ContenidoAudiovisual> contenidos = controller.getContenidos();
        List<actor> actores = controller.getActores();
        List<Investigador> investigadores = controller.getInvestigadores();
        
        assertNotNull(contenidos, "La lista de contenidos no debería ser null");
        assertNotNull(actores, "La lista de actores no debería ser null");
        assertNotNull(investigadores, "La lista de investigadores no debería ser null");
    }
    
    @Test
    void testContenidosCargados() {
        List<ContenidoAudiovisual> contenidos = controller.getContenidos();
        
        // Verificar que se cargaron algunos contenidos
        assertFalse(contenidos.isEmpty(), "Debería haber contenidos cargados");
        
        // Verificar que los contenidos tienen datos válidos
        for (ContenidoAudiovisual contenido : contenidos) {
            assertNotNull(contenido.getTitulo(), "El título no debería ser null");
            assertTrue(contenido.getDuracionEnMinutos() > 0, "La duración debería ser positiva");
            assertNotNull(contenido.getGenero(), "El género no debería ser null");
            assertTrue(contenido.getId() > 0, "El ID debería ser positivo");
        }
    }
    
    @Test
    void testGettersController() {
        // Probar que los getters devuelven listas no null
        assertNotNull(controller.getContenidos());
        assertNotNull(controller.getActores());
        assertNotNull(controller.getInvestigadores());
        
        // Probar que son listas inmutables (copias)
        List<ContenidoAudiovisual> contenidos1 = controller.getContenidos();
        List<ContenidoAudiovisual> contenidos2 = controller.getContenidos();
        
        assertNotSame(contenidos1, contenidos2, "Deberían ser copias diferentes");
    }
    
    @Test
    void testFiltrarPorTipo() {
        // Este método prueba el método auxiliar del controller
        List<ContenidoAudiovisual> contenidos = controller.getContenidos();
        
        // Agregar diferentes tipos de contenido para la prueba
        contenidos.add(new Pelicula("Test Movie", 120, "Action", "Test Studio"));
        contenidos.add(new SerieDeTV("Test Series", 45, "Drama", 2));
        
        List<Pelicula> peliculas = controller.getContenidos().stream()
                .filter(Pelicula.class::isInstance)
                .map(Pelicula.class::cast)
                .toList();
                
        List<SerieDeTV> series = controller.getContenidos().stream()
                .filter(SerieDeTV.class::isInstance)
                .map(SerieDeTV.class::cast)
                .toList();
        
        assertFalse(peliculas.isEmpty(), "Debería haber películas");
        assertFalse(series.isEmpty(), "Debería haber series");
    }
}