package es.upm.fis202526.Model;

import es.upm.fis202526.Persistence.BDPreferenciaArtistica;
import es.upm.fis202526.Persistence.IBDPreferenciaArtistica;

import java.util.HashMap;

public class ParticipanteExterno extends UsuarioConDNI implements IParticipanteExterno {
	private String numTarjeta;
	private HashMap<TDisciplina, PreferenciaArtistica> preferencias;

	public ParticipanteExterno(String nombreUsuario, String nombreCompleto, String email, String contrasennia, String DNI, String numTarjeta) {
		super(nombreUsuario,nombreCompleto,email,contrasennia,DNI);
		this.numTarjeta = numTarjeta;
		this.preferencias = new HashMap<>();
		cargarPreferencias();
	}

	private void cargarPreferencias() {
		IBDPreferenciaArtistica bd = BDPreferenciaArtistica.getInstance();
		IPreferenciaArtistica[] prefs = bd.consultar(this.getEmail());
		for (IPreferenciaArtistica p : prefs) {
			if (p instanceof PreferenciaArtistica) {
				preferencias.put(p.getDisciplina(), (PreferenciaArtistica) p);
			}
		}
	}

	@Override
	public String getNumTarjeta() {
		return numTarjeta;
	}

	@Override
	public void setNumTarjeta(String numTarjeta) {
		this.numTarjeta = numTarjeta;
	}

	@Override
	public int getNumPreferenciaArtistica() {
		return preferencias.size();
	}

	@Override
	public void aniadirPreferenciaArtistica(PreferenciaArtistica preferencia) {
		if (preferencias.size() >= 3) {
			throw new IllegalStateException("Máximo 3 preferencias artísticas");
		}
		TDisciplina disciplina = preferencia.getDisciplina();
		if (!preferencias.containsKey(disciplina)) {
			preferencias.put(disciplina, preferencia);
			BDPreferenciaArtistica.getInstance().insertar(this.getEmail(), preferencia);
		}
	}

	@Override
	public PreferenciaArtistica consultarPreferenciaArtistica(TDisciplina disciplina) {
		return preferencias.get(disciplina);
	}

	@Override
	public void actualizarPreferenciaArtistica(PreferenciaArtistica preferencia) {
		TDisciplina disciplina = preferencia.getDisciplina();
		if (preferencias.containsKey(disciplina)) {
			preferencias.put(disciplina, preferencia);
			BDPreferenciaArtistica.getInstance().actualizar(this.getEmail(), preferencia);
		} else {
			throw new IllegalArgumentException("No existe preferencia para esa disciplina");
		}
	}

	@Override
	public void eliminarPreferenciaArtistica(TDisciplina disciplina) {
		PreferenciaArtistica pref = preferencias.remove(disciplina);
		if (pref != null) {
			BDPreferenciaArtistica.getInstance().borrar(this.getEmail(), disciplina);
		}
	}

	@Override
	public IPreferenciaArtistica[] getPreferencias() {
		return preferencias.values().toArray(new IPreferenciaArtistica[0]);
	}

	@Override
	public void destroy() {
		for (TDisciplina disciplina : preferencias.keySet()) {
			BDPreferenciaArtistica.getInstance().borrar(this.getEmail(), disciplina);
		}
		preferencias.clear();
		super.destroy();
	}
}
