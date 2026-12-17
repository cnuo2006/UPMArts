package es.upm.fis202526.GUI;

import es.upm.fis202526.Model.*;
import es.upm.fis202526.Model.PreferenciaArtistica;
import java.util.Scanner;

public class VistaPreferenciaArtistica {
	private Scanner scanner;

	public VistaPreferenciaArtistica() {
		this.scanner = new Scanner(System.in);
	}


	public void crearPreferenciaArtistica(IParticipanteExterno participante) {
		System.out.println("\n--- Añadir preferencia ---");
		TDisciplina disciplina = introducirDisciplina();
		if (disciplina == null) return;
		int nivel = introducirNivel();
		if (nivel == -1) return;
		PreferenciaArtistica nueva = new PreferenciaArtistica(disciplina, nivel);
		try {
			participante.aniadirPreferenciaArtistica(nueva);
			System.out.println("Preferencia añadida.");
		} catch (RuntimeException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void eliminarPreferenciaArtistica(IParticipanteExterno participante) {
		System.out.println("\n--- Eliminar preferencia ---");
		TDisciplina disciplina = introducirDisciplina();
		if (disciplina == null) return;
		try {
			participante.eliminarPreferenciaArtistica(disciplina);
			System.out.println("Preferencia eliminada.");
		} catch (RuntimeException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void representarPreferenciaArtistica(IParticipanteExterno participante) {
		try {
			System.out.println("\n--- Preferencias artísticas ---");
			if (participante.getNumPreferenciaArtistica() == 0) {
				System.out.println("No hay preferencias.");
				return;
			}
			for (TDisciplina d : TDisciplina.values()) {
				PreferenciaArtistica pref = participante.consultarPreferenciaArtistica(d);
				if (pref != null) {
					mostrarDisciplina(pref);
					mostrarNivel(pref);
				}
			}
		} catch (RuntimeException e) {
			System.out.println("Error al mostrar preferencias: " + e.getMessage());
		}
	}

	public void editarPreferenciaArtistica(IParticipanteExterno participante) {
		System.out.println("\n--- Editar preferencia ---");
		TDisciplina disciplina = introducirDisciplina();
		if (disciplina == null) return;
		PreferenciaArtistica existente = participante.consultarPreferenciaArtistica(disciplina);
		if (existente == null) {
			System.out.println("No existe preferencia para esa disciplina.");
			return;
		}
		System.out.println("Nivel actual: " + existente.getNivel());
		int nuevoNivel = introducirNivel();
		if (nuevoNivel == -1) return;
		existente.setNivel(nuevoNivel);
		try {
			participante.actualizarPreferenciaArtistica(existente);
			System.out.println("Preferencia actualizada.");
		} catch (RuntimeException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	private void mostrarDisciplina(IPreferenciaArtistica pref) {
		System.out.println("Disciplina: " + pref.getDisciplina().toString());
	}

	
	private void mostrarNivel(IPreferenciaArtistica pref) {
		System.out.println("Nivel: " + pref.getNivel());
		System.out.println("------------------------");
	}

	private TDisciplina introducirDisciplina() {
		System.out.print("Disciplina (Musica, Pintura, Teatro): ");
		String texto = scanner.nextLine().trim();
		try {
			return TDisciplina.fromString(texto);
		} catch (RuntimeException e) {
			System.out.println("Disciplina no válida.");
			return null;
		}
	}

	private int introducirNivel() {
		System.out.print("Nivel (1-10): ");
		try {
			int nivel = Integer.parseInt(scanner.nextLine().trim());
			if (nivel < 1 || nivel > 10) {
				System.out.println("Nivel debe estar entre 1 y 10.");
				return -1;
			}
			return nivel;
		} catch (NumberFormatException e) {
			System.out.println("Debe introducir un número.");
			return -1;
		}
	}
}
