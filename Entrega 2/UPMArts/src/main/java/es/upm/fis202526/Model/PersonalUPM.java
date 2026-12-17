package es.upm.fis202526.Model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PersonalUPM extends ParticipanteUPM {

	private final LocalDate fechaAntiguedad;
	private final boolean esPDI;

	public PersonalUPM(String nombreUsuario, String nombreCompleto, String email, String contrasennia, String DNI, String numTarjeta, LocalDate fechaAntiguedad, boolean esPDI) {
		super(nombreUsuario,nombreCompleto,email,contrasennia,DNI,numTarjeta);
		this.fechaAntiguedad = fechaAntiguedad;
		this.esPDI = esPDI;
	}
	
	public String getRolUPM() {
		return esPDI? "PDI":"PAS";
	}

	public double calcularDescuento() {
		long anios = getAntiguedadAnios();
		double descuento = 0.25 + (anios * 0.03);
		return Math.min(descuento, 0.50);
	}

	public long getAntiguedadAnios() {
		return ChronoUnit.YEARS.between(fechaAntiguedad, LocalDate.now());
	}

	public LocalDate getFechaAntiguedad() {
		return this.fechaAntiguedad;
	}

	public boolean isPDI() {
		return this.esPDI;
	}
}
