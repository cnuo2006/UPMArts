package es.upm.fis202526.Controller;
import static org.junit.Assert.*;
import es.upm.fis202526.Factory.*;
import org.junit.Before;
import org.junit.Test;


public class FactoryTest {

    private UsuarioManagerFactory factory;

    @Before
    public void setUp() {
        factory = UsuarioManagerFactory.getInstance();
    }

    // --- PRUEBAS DE CAJA NEGRA: Validación de ParticipanteExterno ---

    @Test(expected = IllegalArgumentException.class)
    public void testParticipanteExternoNickProhibido() {
        // CT: "admin" está explícitamente prohibido en el código de la factoría
        factory.crearUsuario(false, "ParticipanteExterno", "admin", "Nombre", "externo@gmail.com", "Password123456", "12345678A", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testParticipanteExternoEmailUPM() {
        // CT: Un externo no puede tener @upm.es
        factory.crearUsuario(false, "ParticipanteExterno", "nick123", "Nombre", "usuario@upm.es", "Password123456", "12345678A", "1234567890123456");
    }

    // --- PRUEBAS DE CAJA NEGRA: Validación de PersonalUPM ---

    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMRolInvalido() {
        // CT: El rol debe ser PDI o PAS, cualquier otro debe fallar
        factory.crearUsuario(false, "PersonalUPM", "nick123", "Nombre", "personal@upm.es", "Password123456", "12345678A", "1234567890123456", "2020-01-01", "ESTUDIANTE");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMFechaInvalida() {
        // CT: Formato de fecha incorrecto
        factory.crearUsuario(false, "PersonalUPM", "nick123", "Nombre", "personal@upm.es", "Password123456", "12345678A", "1234567890123456", "01-01-2020", "PDI");
    }

    // --- PRUEBAS DE CAJA NEGRA: Validación Genérica ---

    @Test(expected = IllegalArgumentException.class)
    public void testTipoUsuarioNoSoportado() {
        // CT: Tipo inexistente
        factory.crearUsuario(false, "Robot");
    }

    @Test
    public void testCrearAdministradorValido() {
        // CT: Caso de éxito para Administrador
        assertNotNull(factory.crearUsuario(false, "Administrador", "admin123", "Nombre", "admin@corp.com", "Password123456", "600000000"));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testContrasenniaSinMayuscula() {
        // CT-Pass-01
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test1@gmail.com", "pass12345678", "12345678A", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testContrasenniaSinMinuscula() {
        // CT-Pass-02
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test2@gmail.com", "PASS12345678", "12345678A", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testContrasenniaSinNumero() {
        // CT-Pass-03
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test3@gmail.com", "PassWordAlpha", "12345678A", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testContrasenniaCorta() {
        // CT-Pass-04
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test4@gmail.com", "Pass123", "12345678A", "1234567890123456");
    }

    @Test
    public void testContrasenniaValida() {
        // CT-Pass-05
        assertNotNull("La contraseña debe ser aceptada",
                factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test5@gmail.com", "Pass12345678", "12345678A", "1234567890123456"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDNILongitudIncorrecta() {
        // DNI corto (debe tener 8 dígitos + 1 letra)
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test@gmail.com", "Password12345678", "1234567A", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTarjetaLongitudIncorrecta() {
        // Tarjeta debe tener 16 dígitos
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test@gmail.com", "Password12345678", "12345678A", "1234567890123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testParametroVacio() {
        factory.crearUsuario(false, "ParticipanteExterno", "", "Nombre", "externo@gmail.com", "Password123456", "12345678A", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testParametroNulo() {
        factory.crearUsuario(false, "ParticipanteExterno", null, "Nombre", "externo@gmail.com", "Password123456", "12345678A", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorFaltanParametros() {
        factory.crearUsuario(false, "Administrador", "admin123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInstructorFaltanParametros() {
        factory.crearUsuario(false, "Instructor", "inst123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInstructorDniInvalido() {
        factory.crearUsuario(false, "Instructor", "Inst1234", "Nombre", "instructor@gmail.com", "Password123456", "12345A", "ES12345678901234567890");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMFaltanParametros() {
        factory.crearUsuario(false, "EstudianteUPM", "Alum1234");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMDniInvalido() {
        factory.crearUsuario(false, "EstudianteUPM", "Alum1234", "Nombre", "alumno@alumnos.upm.es", "Password123456", "12345A", "1234567890123456", "MAT2026");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMTarjetaInvalida() {
        factory.crearUsuario(false, "EstudianteUPM", "Alum1234", "Nombre", "alumno@alumnos.upm.es", "Password123456", "12345678B", "123", "MAT2026");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMFaltanParametros() {
        factory.crearUsuario(false, "PersonalUPM", "Pers1234");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMDniInvalido() {
        factory.crearUsuario(false, "PersonalUPM", "Pers1234", "Nombre", "personal@upm.es", "Password123456", "12345A", "1234567890123456", "2020-01-01", "PDI");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMTarjetaInvalida() {
        factory.crearUsuario(false, "PersonalUPM", "Pers1234", "Nombre", "personal@upm.es", "Password123456", "12345678C", "123", "2020-01-01", "PDI");
    }

    @Test
    public void testCrearPersonalUPMValidoPAS() {
        assertNotNull(factory.crearUsuario(false, "PersonalUPM", "PersPAS1", "Nombre", "pas@upm.es", "Password123456", "12345678C", "1234567890123456", "2020-01-01", "PAS"));
    }

    @Test
    public void testCrearPersonalUPMValidoPDI() {
        assertNotNull(factory.crearUsuario(false, "PersonalUPM", "PersPDI1", "Nombre", "pdi@upm.es", "Password123456", "12345678D", "1234567890123456", "2020-01-01", "PDI"));
    }

    @Test
    public void testCrearInstructorValido() {
        assertNotNull(factory.crearUsuario(false, "Instructor", "Inst1234", "Nombre", "instructor@gmail.com", "Password123456", "12345678A", "ES1234567890123456789011"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInstructorIBANInvalido() {
        factory.crearUsuario(false, "Instructor", "Inst1234", "Nombre", "instructor@gmail.com", "Password123456", "12345678A", "ES123");
    }

    @Test
    public void testCrearEstudianteUPMValido() {
        assertNotNull(factory.crearUsuario(false, "EstudianteUPM", "Alum1234", "Nombre", "alumno@alumnos.upm.es", "Password123456", "12345678B", "1234567890123456", "MAT2026"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMEmailExterno() {
        factory.crearUsuario(false, "EstudianteUPM", "Alum1234", "Nombre", "alumno@gmail.com", "Password123456", "12345678B", "1234567890123456", "MAT2026");
    }

    // --- Pruebas exhaustivas para Administrador ---
    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorNombreCompletoVacio() {
        factory.crearUsuario(false, "Administrador", "Admin1", "", "admin@upm.es", "Password123456", "600000000");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorTelefonoVacio() {
        factory.crearUsuario(false, "Administrador", "Admin1", "Nombre", "admin@upm.es", "Password123456", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorNickInvalido() {
        factory.crearUsuario(false, "Administrador", "ad", "Nombre", "admin@upm.es", "Password123456", "600000000");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorEmailInvalido() {
        factory.crearUsuario(false, "Administrador", "Admin1", "Nombre", "adminupm.es", "Password123456", "600000000");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorPassInvalida() {
        factory.crearUsuario(false, "Administrador", "Admin1", "Nombre", "admin@upm.es", "pass123", "600000000");
    }

    // --- Pruebas exhaustivas para Instructor ---
    @Test(expected = IllegalArgumentException.class)
    public void testInstructorNombreCompletoVacio() {
        factory.crearUsuario(false, "Instructor", "Inst1", "", "inst@gmail.com", "Password123456", "12345678A", "ES12345678901234567890");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInstructorNickInvalido() {
        factory.crearUsuario(false, "Instructor", "in", "Nombre", "inst@gmail.com", "Password123456", "12345678A", "ES12345678901234567890");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInstructorEmailInvalido() {
        factory.crearUsuario(false, "Instructor", "Inst1", "Nombre", "instgmail.com", "Password123456", "12345678A", "ES12345678901234567890");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInstructorPassInvalida() {
        factory.crearUsuario(false, "Instructor", "Inst1", "Nombre", "inst@gmail.com", "pass123", "12345678A", "ES12345678901234567890");
    }

    // --- Pruebas exhaustivas para EstudianteUPM ---
    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMNombreCompletoVacio() {
        factory.crearUsuario(false, "EstudianteUPM", "Alum1", "", "alumno@alumnos.upm.es", "Password123456", "12345678B", "1234567890123456", "MAT2026");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMMatriculaVacia() {
        factory.crearUsuario(false, "EstudianteUPM", "Alum1", "Nombre", "alumno@alumnos.upm.es", "Password123456", "12345678B", "1234567890123456", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMNickInvalido() {
        factory.crearUsuario(false, "EstudianteUPM", "al", "Nombre", "alumno@alumnos.upm.es", "Password123456", "12345678B", "1234567890123456", "MAT2026");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEstudianteUPMPassInvalida() {
        factory.crearUsuario(false, "EstudianteUPM", "Alum1", "Nombre", "alumno@alumnos.upm.es", "pass123", "12345678B", "1234567890123456", "MAT2026");
    }

    // --- Pruebas exhaustivas para PersonalUPM ---
    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMNombreCompletoVacio() {
        factory.crearUsuario(false, "PersonalUPM", "Pers1", "", "personal@upm.es", "Password123456", "12345678C", "1234567890123456", "2020-01-01", "PDI");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMNickInvalido() {
        factory.crearUsuario(false, "PersonalUPM", "pe", "Nombre", "personal@upm.es", "Password123456", "12345678C", "1234567890123456", "2020-01-01", "PDI");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDNIFormatoIncorrecto() {
        // CT: DNI con la longitud correcta (9) pero sin la letra al final
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test@gmail.com", "Password123456", "123456789", "1234567890123456");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTarjetaContieneLetras() {
        // CT: Tarjeta con longitud 16 pero que contiene letras
        factory.crearUsuario(false, "ParticipanteExterno", "nick1234", "Nombre", "test@gmail.com", "Password123456", "12345678A", "12345678901234AB");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPersonalUPMPassInvalida() {
        factory.crearUsuario(false, "PersonalUPM", "Pers1", "Nombre", "personal@upm.es", "pass123", "12345678C", "1234567890123456", "2020-01-01", "PDI");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorTelefonoCorto() {
        // CT: Teléfono de 8 dígitos en lugar de 9
        factory.crearUsuario(false, "Administrador", "Admin1", "Nombre", "admin@upm.es", "Password123456", "60000000");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAdministradorTelefonoLargo() {
        // CT: Teléfono de 10 dígitos
        factory.crearUsuario(false, "Administrador", "Admin1", "Nombre", "admin@upm.es", "Password123456", "6000000001");
    }

    @Test
    public void testCrearParticipanteExternoValido() {
        assertNotNull(factory.crearUsuario(false, "ParticipanteExterno", "Externo1", "Nombre Completo", "externo@yahoo.com", "Password123456", "12345678Z", "1234567890123456"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInstructorIBANSinCodigoPais() {
        // CT: Longitud correcta (24) pero sin empezar por letras (ej: "ES")
        factory.crearUsuario(false, "Instructor", "Inst1234", "Nombre", "instructor@gmail.com", "Password123456", "12345678A", "123456789012345678901234");
    }

}
