import tics.itess.domain.FJMP;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FJMPTest {
    
    @Test
    public void testConstructorYAgregarObservacion() {
        FJMP fjmp = new FJMP(1, "Francisco", "Docente", "Programación");
        fjmp.agregarObservacion("Revisar portafolio");
        fjmp.agregarObservacion("Falta actividad extra");

        assertEquals(2, fjmp.getObservaciones().size());
        assertEquals("Francisco", fjmp.getNombre());
        assertEquals("Docente", fjmp.getRol());
        assertEquals("Programación", fjmp.getAsignatura());
    }
    
}
