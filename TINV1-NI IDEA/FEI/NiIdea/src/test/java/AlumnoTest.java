import tics.itess.domain.Alumno;
import tics.itess.domain.Portafolio;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AlumnoTest {
@Test
    public void testConstructorYGettersSetters() {
        Portafolio port = new Portafolio(1, 101, 9.5, true);
        Alumno alumno = new Alumno(101, "Juan", "TI701-101", "TI", 7, 9.0, "Kardex.pdf", port);

        assertEquals(101, alumno.getId());
        assertEquals("Juan", alumno.getNombre());
        assertEquals("TI701-101", alumno.getMatricula());
        assertEquals("TI", alumno.getCarrera());
        assertEquals(7, alumno.getSemestre());
        assertEquals(9.0, alumno.getPromedioGeneral());
        assertEquals("Kardex.pdf", alumno.getKardex());
        assertEquals(port, alumno.getPortafolio());

        alumno.setNombre("Pedro");
        assertEquals("Pedro", alumno.getNombre());
    }

    @Test
    public void testMostrarInfoAlumno() {
        Alumno alumno = new Alumno();
        alumno.setNombre("Ana");
        alumno.setMatricula("TI701-202");
        alumno.setCarrera("TI");

        assertEquals("Ana (TI701-202) - Carrera: TI", alumno.mostrarInfoAlumno());
    }
}
