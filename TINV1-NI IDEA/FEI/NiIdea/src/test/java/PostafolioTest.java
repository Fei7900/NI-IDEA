import tics.itess.domain.Portafolio;
import tics.itess.domain.Logro;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PostafolioTest { 
    @Test
    public void testConstructorYAgregarLogroYProyecto() {
        Portafolio port = new Portafolio(1, 101, 9.5, true);
        Logro logro = new Logro(1, "Certificación", "Java Foundations", "2025-10-01", "Académico");

        port.agregarLogro(logro);
        port.agregarProyecto("Sistema de Ventas");

        assertEquals(1, port.getListaLogros().size());
        assertEquals(1, port.getProyectos().size());
        assertEquals(true, port.isCertificacionJava());
        assertEquals(9.5, port.getPromedioProgramacion());
    }

    @Test
    public void testResumenPortafolio() {
        Portafolio port = new Portafolio(1, 101, 9.5, true);
        port.agregarProyecto("Proyecto 1");
        port.agregarLogro(new Logro(1, "Proyecto", "App Web", "2025-10-03", "Académico"));

        String resumen = port.resumenPortafolio();
        assertTrue(resumen.contains("Portafolio ID: 1"));
        assertTrue(resumen.contains("Proyectos: 1"));
        assertTrue(resumen.contains("Logros: 1"));
    }
}
