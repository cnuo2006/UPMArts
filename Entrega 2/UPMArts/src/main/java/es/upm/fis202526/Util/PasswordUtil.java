package es.upm.fis202526.Util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    public static String hashContrasennia(String plano) {
        if (plano == null) return null;
        // Si ya parece un hash BCrypt, lo devolvemos sin modificar
        if (plano.startsWith("$2a$") || plano.startsWith("$2b$") || plano.startsWith("$2y$")) {
            return plano;
        }
        return BCrypt.hashpw(plano, BCrypt.gensalt());
    }

    public static boolean verificarContrasennia(String plano, String hashed) {
        if (plano == null || hashed == null) {
            return false;
        }
        return BCrypt.checkpw(plano, hashed);
    }
}
