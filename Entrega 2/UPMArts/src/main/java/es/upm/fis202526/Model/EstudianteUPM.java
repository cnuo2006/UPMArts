package es.upm.fis202526.Model;

public class EstudianteUPM extends ParticipanteUPM {
	private String numMatricula;

	public EstudianteUPM(String nombreUsuario, String nombreCompleto, String email, String contrasennia, String DNI, String numTarjeta, String numMatricula) {
		super(nombreUsuario, nombreCompleto, email, contrasennia, DNI, numTarjeta);
		this.numMatricula = numMatricula;
	}

	@Override
	public String getRolUPM() {
		return "Estudiante";
	}

	@Override
	public double calcularDescuento() {
		return 0.25;
	}

	public String getNumMatricula() {
		return numMatricula;
	}

	public void setNumMatricula(String numMatricula) {
		this.numMatricula = numMatricula;
	}
}

