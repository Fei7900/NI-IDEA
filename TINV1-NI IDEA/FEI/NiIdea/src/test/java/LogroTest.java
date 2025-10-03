import tics.itess.domain.Logro;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LogroTest {
    @Test
    public void testConstructorYGettersSetters() {
        Logro logro = new Logro(1, "Proyecto", "Proyecto Java", "2025-10-03", "Académico");

        assertEquals(1, logro.getId());
        assertEquals("Proyecto", logro.getCategoria());
        assertEquals("Proyecto Java", logro.getDescripcion());
        assertEquals("2025-10-03", logro.getFecha());
        assertEquals("Académico", logro.getTipo());

        logro.setDescripcion("Proyecto Spring");
        assertEquals("Proyecto Spring", logro.getDescripcion());
    }

    @Test
    public void testMostrarDetalles() {
        Logro logro = new Logro(1, "Certificación", "Java Foundations", "2025-10-01", "Académico");
        String esperado = "Académico - Certificación: Java Foundations (2025-10-01)";
        assertEquals(esperado, logro.mostrarDetalles());
    }
}
