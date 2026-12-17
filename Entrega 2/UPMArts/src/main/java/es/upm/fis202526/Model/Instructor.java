package es.upm.fis202526.Model;

public class Instructor extends UsuarioConDNI
{
	private String IBAN;
	public Instructor(String nombreUsuario, String nombreCompleto, String email, String contrasennia, String DNI, String IBAN) {
		super(nombreUsuario, nombreCompleto, email, contrasennia, DNI);
		this.IBAN = IBAN;
	}
	
	public String getIBAN() {
		return IBAN;
	}
	
	public void setIBAN(String IBAN) {
		this.IBAN = IBAN;
	}
}
