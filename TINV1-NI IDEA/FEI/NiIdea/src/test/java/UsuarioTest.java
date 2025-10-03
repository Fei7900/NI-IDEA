import tics.itess.domain.Usuario;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {
    
    @Test
    public void testConstructorYGettersSetters() {
        Usuario usuario = new Usuario(1, "juan", "1234", "alumno", "juan@itess.edu.mx");

        assertEquals(1, usuario.getId());
        assertEquals("juan", usuario.getUsername());
        assertEquals("1234", usuario.getPassword());
        assertEquals("alumno", usuario.getRol());
        assertEquals("juan@itess.edu.mx", usuario.getEmail());

        usuario.setPassword("4321");
        assertEquals("4321", usuario.getPassword());
    }
}
