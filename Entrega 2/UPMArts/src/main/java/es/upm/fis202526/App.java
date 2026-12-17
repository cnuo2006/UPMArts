package es.upm.fis202526;

import es.upm.fis202526.Controller.ListaUsuarios;
import es.upm.fis202526.Factory.UsuarioManagerFactory;
import es.upm.fis202526.GUI.VistaUsuario;
import es.upm.fis202526.Model.Administrador;
import es.upm.fis202526.Util.PrecreacionAdministrador;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        // Precargar administrador
        PrecreacionAdministrador.precrearAdministrador();

        new VistaUsuario().mostrarMenuPrincipal();
    }
}
