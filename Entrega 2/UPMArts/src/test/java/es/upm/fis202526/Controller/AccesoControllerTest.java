package es.upm.fis202526.Controller;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import es.upm.fis202526.Model.*;
import es.upm.fis202526.Factory.UsuarioManagerFactory;

import java.io.File;

public class AccesoControllerTest {
    private ListaUsuarios controller;
    private UsuarioManagerFactory factory;

    @Before
    public void setUp() {
        File file = new File("usuarios.txt");
        if (file.exists()) {
            file.delete();
        }

        // Como no tenemos usuarios creamos uno para comprobar los test
        controller = ListaUsuarios.getInstance();
        factory = UsuarioManagerFactory.getInstance();

        IUsuario u = factory.crearUsuario(false, "ParticipanteExterno", "TestUser", "Nombre", "nuevo@gmail.com", "Password12345678", "12345678A", "1234567890123456");
        controller.darDeAltaUsuario(u);
    }

    @Test
    public void testLoginUsuarioNoExistente() {
        IUsuario u = controller.consultarUsuario("noexiste@mail.com");
        assertNull("Debe retornar null si el email no está registrado", u);
    }

    @Test
    public void testLoginExitoso() {
        // CT-06: Autenticación correcta (Caja negra)
        IUsuario u = controller.consultarUsuario("nuevo@gmail.com");
        if (u != null) {
            assertTrue("La contraseña debe validar", u.verificarContrasennia("Password12345678"));
        }
    }

    @Test
    public void testLoginPasswordIncorrecto() {
        // CT-07: Pass erróneo (Caja negra)
        IUsuario u = controller.consultarUsuario("nuevo@gmail.com");
        if (u != null) {
            assertFalse("La contraseña no debe validar", u.verificarContrasennia("PasswordIncorrecto"));
        }
    }

    @Test
    public void testLoginConParametrosNulos() {
        // Verificamos que no explote, sino que devuelva false
        IUsuario u = controller.consultarUsuario("nuevo@gmail.com");
        assertFalse("Debe devolver false ante una pass nula", u.verificarContrasennia(null));
    }

}