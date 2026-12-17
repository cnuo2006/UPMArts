package es.upm.fis202526.Model;

public abstract class UsuarioConDNI extends Usuario {
	protected String DNI;

	public UsuarioConDNI(String nombreUsuario, String nombreCompleto, String email, String contrasennia, String DNI) {
		super(nombreUsuario, nombreCompleto, email, contrasennia);
		this.DNI = DNI;
	}

	public String getDNI() {
		return DNI;
	}
	
	public void setDNI(String DNI) {
		this.DNI = DNI;
	}
}
