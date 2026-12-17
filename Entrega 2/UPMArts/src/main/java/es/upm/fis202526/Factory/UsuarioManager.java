package es.upm.fis202526.Factory;

import es.upm.fis202526.Model.IUsuario;

public interface UsuarioManager {
	IUsuario crearUsuario(boolean fromPersistence, Object... args);
}
