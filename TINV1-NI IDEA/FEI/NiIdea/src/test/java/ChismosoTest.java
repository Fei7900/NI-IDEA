import tics.itess.domain.Chismoso;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ChismosoTest { 
     @Test
    public void testConstructorYAgregarComentario() {
        Chismoso ch = new Chismoso(1, "Pedro", 5);
        ch.agregarComentario("Buen trabajo");
        ch.agregarComentario("Falta documentación");

        assertEquals(2, ch.getComentarios().size());
        assertEquals("Pedro", ch.getNombre());
        assertEquals(5, ch.getReputacion());
    }
}
