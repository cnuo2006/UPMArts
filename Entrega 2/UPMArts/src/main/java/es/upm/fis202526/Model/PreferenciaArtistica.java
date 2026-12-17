package es.upm.fis202526.Model;


import es.upm.fis202526.Persistence.*;

import java.util.Objects;

public class PreferenciaArtistica implements IPreferenciaArtistica {
	private TDisciplina disciplina;
	private int nivel;


	public PreferenciaArtistica(TDisciplina disciplina, int nivel) {
		if (nivel < 1 || nivel > 10) {
			throw new IllegalArgumentException("Nivel debe estar entre 1 y 10");
		}
		this.disciplina = disciplina;
		this.nivel = nivel;

	}

	@Override
	public TDisciplina getDisciplina() {
		return disciplina;
	}

	@Override
	public void setDisciplina(TDisciplina disciplina) {
		this.disciplina = disciplina;
	}

	@Override
	public int getNivel() {
		return nivel;
	}

	@Override
	public void setNivel(int nivel) {
		if (nivel < 1 || nivel > 10)
			throw new IllegalArgumentException("Nivel entre 1 y 10");
		this.nivel = nivel;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof PreferenciaArtistica)) return false;
		PreferenciaArtistica pref = (PreferenciaArtistica) obj;
		return Objects.equals(disciplina, pref.disciplina);
	}
	@Override
	public int hashCode() { return Objects.hash(disciplina); }

}
