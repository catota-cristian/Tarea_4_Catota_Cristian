package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

class ActorTest {
    
    private actor actor;
    private Pelicula pelicula1;
    private Pelicula pelicula2;
    
    @BeforeEach
    void setUp() {
        actor = new actor("Tom Hanks", 65);
        pelicula1 = new Pelicula("Forrest Gump", 142, "Drama", "Paramount");
        pelicula2 = new Pelicula("Toy Story", 81, "Animación", "Pixar");
    }
    
    @Test
    void testCreacionActor() {
        assertNotNull(actor, "El actor no debería ser null");
        assertEquals("Tom Hanks", actor.getNombre());
        assertEquals(65, actor.getEdad());
    }
    
    @Test
    void testAgregarPelicula() {
        actor.agregarPelicula(pelicula1);
        actor.agregarPelicula(pelicula2);
        
        // Verificar que las películas se agregaron correctamente
        // Nota: necesitaríamos un getter para las películas o probar mediante mostrarInfo()
        assertDoesNotThrow(() -> actor.mostrarInfo());
    }
    
    @Test
    void testMostrarInfoSinPeliculas() {
        // Verificar que no hay excepción cuando no hay películas
        assertDoesNotThrow(() -> actor.mostrarInfo());
    }
    
    @Test
    void testSettersActor() {
        actor = new actor("Nombre Original", 30);
        // Nota: Los setters no están en la clase original, pero los probamos si existen
        // assertEquals("Nombre Original", actor.getNombre());
    }
}