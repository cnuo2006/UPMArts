package es.upm.fis202526.Util;

import es.upm.fis202526.Controller.ListaUsuarios;
import es.upm.fis202526.Factory.UsuarioManagerFactory;
import es.upm.fis202526.Model.Administrador;

public class PrecreacionAdministrador {
    public static void precrearAdministrador() {
        ListaUsuarios controller = ListaUsuarios.getInstance();
        if (controller.consultarUsuario("admin@upmarts.com") == null) {
            try {
                Administrador admin = (Administrador) UsuarioManagerFactory.getInstance().crearUsuario(
                        false,
                        "Administrador",
                        "admin",
                        "Administrador del Sistema",
                        "admin@upmarts.com",
                        "Admin1234567",
                        "900000000"
                );
                controller.darDeAltaUsuario(admin);
                System.out.println("[Sistema] Administrador pre-creado: admin@upmarts.com / Admin1234");
            } catch (IllegalArgumentException e) {
                System.out.println("[Sistema] No se pudo crear el administrador por defecto: " + e.getMessage());
            }
        }
    }
}
