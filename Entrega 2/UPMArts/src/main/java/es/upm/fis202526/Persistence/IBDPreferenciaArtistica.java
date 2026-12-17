package es.upm.fis202526.Persistence;

import es.upm.fis202526.Model.*;

public interface IBDPreferenciaArtistica {
	void insertar(String email, IPreferenciaArtistica preferencia);
	IPreferenciaArtistica[] consultar(String email);
	void actualizar(String email, IPreferenciaArtistica preferencia);
	void borrar(String email, TDisciplina disciplina);
}
