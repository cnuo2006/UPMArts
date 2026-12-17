package es.upm.fis202526.Model;

public interface IParticipanteExterno {
	String getNumTarjeta();
	void setNumTarjeta(String numTarjeta);
	int getNumPreferenciaArtistica();
	void aniadirPreferenciaArtistica(PreferenciaArtistica preferenciaArtistica);
	PreferenciaArtistica consultarPreferenciaArtistica(TDisciplina disciplina);
	void actualizarPreferenciaArtistica(PreferenciaArtistica preferenciaArtistica);
	void eliminarPreferenciaArtistica(TDisciplina disciplina);
	IPreferenciaArtistica[] getPreferencias();
}
