package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContenidoAudiovisualTest {
    
    private Pelicula pelicula;
    private SerieDeTV serie;
    private Documental documental;
    
    @BeforeEach
    void setUp() {
        pelicula = new Pelicula("Avatar", 162, "Ciencia Ficción", "20th Century Studios");
        serie = new SerieDeTV("Game of Thrones", 60, "Fantasia", 8);
        documental = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
    }
    
    @Test
    void testCreacionContenidos() {
        assertNotNull(pelicula);
        assertNotNull(serie);
        assertNotNull(documental);
    }
}