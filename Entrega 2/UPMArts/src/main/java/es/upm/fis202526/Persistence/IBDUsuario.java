package es.upm.fis202526.Persistence;

import es.upm.fis202526.Model.IUsuario;

public interface IBDUsuario {
	void insertar(IUsuario usuario);
	IUsuario seleccionar(String email);
	void actualizar(IUsuario usuario);
	void borrar(String email);
}
