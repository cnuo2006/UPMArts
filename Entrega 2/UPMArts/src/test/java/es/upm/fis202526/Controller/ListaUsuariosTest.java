package es.upm.fis202526.Controller;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import es.upm.fis202526.Model.*;
import es.upm.fis202526.Factory.UsuarioManagerFactory;

import java.io.File;
import java.io.PrintWriter;

public class ListaUsuariosTest {
    private ListaUsuarios controller;
    private UsuarioManagerFactory factory;

    @Before
    public void setUp() {
        try {
            File file = new File("usuarios.txt");
            if (file.exists()) {
                new PrintWriter(file).close();
            }
        } catch (Exception e) {
        }
        controller = ListaUsuarios.getInstance();
        factory = UsuarioManagerFactory.getInstance();

    }

    @Test
    public void testDarDeAltaUsuarioValido() {
        String emailTest = "nuevodos@mail.com";
        String nicknick="Nick5";
        // CT-01: Alta exitosa
        IUsuario u = factory.crearUsuario(false, "ParticipanteExterno", nicknick, "Nombre", emailTest, "Password12345678", "12345678A", "1234567890123456");
        controller.darDeAltaUsuario(u);

        // Ahora consultamos el mismo email que usamos para crear
        assertNotNull("El usuario debe estar registrado en el controlador", controller.consultarUsuario(emailTest));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmailDuplicado() {
        // CT-02: Registro de email existente (Caja negra)
        IUsuario u1 = factory.crearUsuario(false, "ParticipanteExterno", "user1234", "Nombre", "dup@mail.com", "Password12345678", "12345678A", "1234567890123456");
        controller.darDeAltaUsuario(u1);
        controller.darDeAltaUsuario(u1);
    }

    @Test
    public void testConsultarUsuarioInexistente() {
        // Caso de borde: Buscar algo que no está en la BD
        assertNull("La búsqueda de un usuario inexistente debe retornar null", controller.consultarUsuario("noexiste@mail.com"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAltaUsuarioNickProhibido() {
        IUsuario u = factory.crearUsuario(false, "ParticipanteExterno", "admin", "Nombre", "test@mail.com", "Password12345678", "12345678A", "1234567890123456");
        controller.darDeAltaUsuario(u);
    }
}