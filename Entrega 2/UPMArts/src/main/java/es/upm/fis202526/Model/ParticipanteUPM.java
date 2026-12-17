package es.upm.fis202526.Model;

public abstract class ParticipanteUPM extends ParticipanteExterno implements IParticipanteUPM {

	public ParticipanteUPM(String nombreUsuario, String nombreCompleto, String email, String contrasennia, String DNI, String numTarjeta){
		super(nombreUsuario,nombreCompleto,email,contrasennia,DNI,numTarjeta) ;
	}

	public abstract String getRolUPM();

	public abstract double calcularDescuento();
}
